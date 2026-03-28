package com.KM.FS.Service;

import com.KM.FS.Entity.Food;
import com.KM.FS.Entity.FoodSubCat;
import com.KM.FS.Repository.FoodRepo;
import com.KM.FS.Repository.FoodSubCatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodEntry {
    @Autowired
    private FoodRepo foodRepo;
    @Autowired
    private FoodSubCatRepo foodSubCatRepo;
    public void saveFood(Food food){
        foodRepo.save(food);
    }public void saveSubFood(FoodSubCat foodSubCat){
        foodSubCatRepo.save(foodSubCat);
    }public List<Food> getFood(){
        List<Food> list=foodRepo.findAll();
        return list;
    }
    public Optional<Food> getFoodById(Long id){
        Optional<Food> f=foodRepo.findById(id);
        return f;
    }public Food updateFood(Long id,Boolean f){
        Food food=foodRepo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        food.setIsAvailable(f);
        return foodRepo.save(food);
    }
    public FoodSubCat updateSubFood(Long id,Boolean f){
        FoodSubCat food=foodSubCatRepo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));
        food.setIsAvailable(f);
        return foodSubCatRepo.save(food);
    }
}
