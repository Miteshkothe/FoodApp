package com.KM.FS.Controller;

import com.KM.FS.Entity.OrderItem;
import com.KM.FS.Entity.Orders;
import com.KM.FS.Entity.User;
import com.KM.FS.Enums.OrderStatus;
import com.KM.FS.Service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
@RestController
@RequestMapping("/Order")
@CrossOrigin(origins = "*")
@Slf4j
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/getAll")
    public ResponseEntity<List<Orders>> getAll(){
        try{
            return new ResponseEntity<>(orderService.getAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
    @GetMapping("/getUserAll")
    public ResponseEntity<List<Orders>> getAllUser(){
        try{
            return new ResponseEntity<>(orderService.getUserAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
    @PostMapping
    public ResponseEntity<Orders> order(@RequestBody Orders orders){
        try{
            Orders saved=orderService.order(orders);
            messagingTemplate.convertAndSend("/topic/orders", saved);
            return new ResponseEntity<>(saved, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error ",e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/id/{id}/{o}")
    public ResponseEntity<Orders> updateStatus(@PathVariable Long id,@PathVariable OrderStatus o){
        try{
            Orders updated=orderService.updateSatus(o,id);
            messagingTemplate.convertAndSend("/topic/orders/update", updated);
            return new ResponseEntity<>(updated,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
