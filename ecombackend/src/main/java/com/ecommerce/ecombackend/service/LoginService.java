package com.ecommerce.ecombackend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Admin;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.repository.AdminRepo;
import com.ecommerce.ecombackend.repository.UserRepo;

import org.springframework.security.core.userdetails.User;

@Service
public class LoginService implements UserDetailsService {
     @Autowired
     private AdminRepo admin_repo;
     @Autowired
     private UserRepo user_repo;
    @Override
    public UserDetails loadUserByUsername(String useremail) throws UsernameNotFoundException {
          Users user = user_repo.findByUseremail(useremail);
          Admin admin = admin_repo.findByAdminemail(useremail);
          List<GrantedAuthority>authorities = new ArrayList<>();
          if(user==null && admin==null)
          {
             throw  new UserNotFound("user not found");
          }
          else
          {
                if(user==null)
                {  
                        authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
                        return new User(admin.getAdminemail(), admin.getAdminpassword(), authorities);  
                }
                else
                {
                        authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
                        return new User(user.getUseremail(), user.getUserpassword(), authorities);  
                }
                
          }
          
    }

}
