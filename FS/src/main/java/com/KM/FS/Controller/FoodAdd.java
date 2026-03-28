package com.KM.FS.Controller;

import com.KM.FS.Entity.Food;
import com.KM.FS.Entity.FoodSubCat;
import com.KM.FS.Repository.FoodSubCatRepo;
import com.KM.FS.Service.FoodEntry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/Food")
@Slf4j
public class FoodAdd {
    @Autowired
    private FoodEntry foodEntry;
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/food")
    public ResponseEntity<String> addFood(@RequestBody Food food){
        try{
            foodEntry.saveFood(food);
            return new ResponseEntity<>(food.getFoodName()+" add", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("exist",HttpStatus.BAD_REQUEST);
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/subfood")
    public ResponseEntity<String> addSubFood(@RequestBody FoodSubCat foodSubCat){
        try{
            foodEntry.saveSubFood(foodSubCat);
            return new ResponseEntity<>(foodSubCat.getFoodName()+" add", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("exist",HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/food")
    public ResponseEntity<List<Food>> getAll(){
        try{
        return new ResponseEntity<>(foodEntry.getFood(),HttpStatus.OK);} catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/food/id/{id}")
    public ResponseEntity<Optional<Food>> getFoodById(@PathVariable Long id){
        try{
        return new ResponseEntity<>(foodEntry.getFoodById(id),HttpStatus.OK);}
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/id/{id}/{flag}")
    public ResponseEntity<Food> updateFood(@PathVariable Long id,@PathVariable Boolean flag){
        try{
            return new ResponseEntity<>(foodEntry.updateFood(id,flag),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/subfood/id/{id}/{flag}")
    public ResponseEntity<FoodSubCat> updateSubFood(@PathVariable Long id,@PathVariable Boolean flag){
        try{
            return new ResponseEntity<>(foodEntry.updateSubFood(id,flag),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
