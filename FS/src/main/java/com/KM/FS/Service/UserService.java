package com.KM.FS.Service;

import com.KM.FS.Entity.User;
import com.KM.FS.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        User user=userRepo.findByUserName(userName);
        if(user==null) {
            throw new UsernameNotFoundException(userName);
        }
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUserName())
                .password(user.getPassword())
                .authorities(user.getRoles().toArray(new String[0]))
                .build();
    }
    public User findByUserName(String userName){
        User user=userRepo.findByUserName(userName);
        return user;
    }

}