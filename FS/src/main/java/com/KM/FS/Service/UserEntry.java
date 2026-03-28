package com.KM.FS.Service;

import com.KM.FS.Entity.User;
import com.KM.FS.Repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;

@Service
public class UserEntry {
    @Autowired
    private UserRepo userRepo;
    private static final PasswordEncoder passwordEncode=new BCryptPasswordEncoder();
    private static final Logger logger= LoggerFactory.getLogger(UserEntry.class);
    public void saveUser(User user){
        userRepo.save(user);
    }
    public void saveNew(User user){
        try{
            user.setPassword(passwordEncode.encode(user.getPassword()));
            user.setRoles(Arrays.asList("ROLE_USER"));
            user.setCreateAt(LocalDateTime.now());
            userRepo.save(user);}
        catch (Exception e){
            logger.error("same username",e);
        }
    }
}
