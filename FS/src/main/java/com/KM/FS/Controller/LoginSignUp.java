package com.KM.FS.Controller;

import com.KM.FS.Entity.User;
import com.KM.FS.Service.UserEntry;
import com.KM.FS.Service.UserService;
import com.KM.FS.Utils.JWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
@Slf4j
public class LoginSignUp {
    @Autowired
    private UserEntry userEntry;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserService userService;
    @Autowired
    private JWT jwtUtil;
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));
            UserDetails userDetails = userService.loadUserByUsername(user.getUserName());
            String jwt=jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            log.error("Eexception ocurred while creating token",e);
            return new ResponseEntity<>("Incorrect password",HttpStatus.BAD_REQUEST);
        }

    }
    @PostMapping("/signUp")
    public ResponseEntity<String> signUp(@RequestBody User user){
        try{
        userEntry.saveNew(user);
        return new ResponseEntity<>(user.getFirstName()+"save", HttpStatus.OK);}
        catch (Exception e){
            return new ResponseEntity<>("User exits",HttpStatus.BAD_REQUEST);
        }
    }
}
