package com.KM.FS.Service;

import com.KM.FS.Entity.*;
import com.KM.FS.Enums.OrderStatus;
import com.KM.FS.Enums.PaymentStatus;
import com.KM.FS.Repository.FoodSubCatRepo;
import com.KM.FS.Repository.OrderItemRepo;
import com.KM.FS.Repository.OrderRepo;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private FoodSubCatRepo foodSubCatRepo;
    @Autowired
    private OrderItemRepo orderItemRepo;
    @Autowired
    private UserService userService;
    public Orders order(Orders orders){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String userName= auth.getName();
        User user=userService.findByUserName(userName);
        Double total=0.0;
        for(OrderItem o:orders.getItems()){
            FoodSubCat f=foodSubCatRepo.findById(o.getFoodSubCat().getId()).orElseThrow();
            o.setFoodSubCat(f);
            Double price=(o.getQuantity())*(f.getPrice());
            o.setTotalPrice(price);
            o.setStatus(OrderStatus.ACCEPTED);
            o.setOrder(orders);
            total+=price;
        }orders.setTotal(total);
        orders.setUser(user);
        orders.setLocalDateTime(LocalDateTime.now());
        orders.setPaymentStatus(PaymentStatus.SUCCESSFUL);
        return orderRepo.save(orders);
    }
    public List<Orders> getAll(){
        return orderRepo.findAll();
    }
    public List<Orders> getUserAll(){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String userName= auth.getName();
        User user=userService.findByUserName(userName);
        List<Orders> list= Collections.singletonList(orderRepo.findById(user.getId()).orElseThrow());
        return list;
    }
    public Orders updateSatus(OrderStatus orderStatus,Long id){
        Orders o=orderRepo.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        List<OrderItem> list=o.getItems();

        for(OrderItem ot:list){
            ot.setStatus(orderStatus);
        }
        orderRepo.save(o);
        return o;
    }

}
