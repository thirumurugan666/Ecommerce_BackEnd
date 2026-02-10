package com.ecommerce.ecombackend.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.Dto.LoginModal;
import com.ecommerce.ecombackend.Dto.UserResponseDto;
import com.ecommerce.ecombackend.exception.UserAlreadyExsist;
import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Cart;
import com.ecommerce.ecombackend.model.Order;
import com.ecommerce.ecombackend.model.Payment;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.repository.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo user_repo; 
    @Autowired
    private  AuthenticationManager auth_manager;
    @Autowired
    private ModelMapper modelmapper;
    @Autowired
    private JwtToken jwt_token;
    public ResponseEntity<String> addUser(Users user) 
    {
      BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
      Users exsistuser = user_repo.findByUseremail(user.getUseremail());
      if(exsistuser!=null)
      { 
          throw new UserAlreadyExsist("User alreay exsist");
      }
      else
      {
        user.setUserpassword(bCryptPasswordEncoder.encode(user.getUserpassword()));
        user_repo.save(user);
        return ResponseEntity.status(200).body("User Added successfully...");
      }
    }
    
    public ResponseEntity<String> updateUser(Users user) 
    {
     //user.setUserpassword(new BCryptPasswordEncoder().encode(user.getUserpassword()));
      Users exuser = user_repo.findById(user.getUserid()).orElse(null);
       
      if(exuser==null)
      {
          throw new UserNotFound("User "+user.getUserid()+" Not Found");
      }
      else
      {
        exuser.setUserpassword(new BCryptPasswordEncoder().encode(exuser.getUserpassword()));
       user_repo.save(user);
       return ResponseEntity.status(201).body("User Updated...");
      }
    }
    public ResponseEntity<String> deleteUser(int id) 
    {
      Users exuser = user_repo.findById(id).orElse(null);
      if(exuser==null)
      {
          throw new UserNotFound("User "+id+" Not Found");
      }
      else
      {
       user_repo.deleteById(id);
       return ResponseEntity.status(204).body("User Deleted successfully...");
      }
    }
    public List<Users> getall() 
    {
       return user_repo.findAll();
    }

    public ResponseEntity<Object> getUser(int userid) {
         Users user = user_repo.findById(userid).orElse(null);
        
         if(user==null)
         {
           throw new UserNotFound("user "+ userid + " not found");
         }
         else
         {
           UserResponseDto userdto=modelmapper.map(user,UserResponseDto.class);
           return ResponseEntity.status(200).body(userdto);
         }
    }
    public ResponseEntity<List<Cart>> getCart(int userid)
    {
         Users user = user_repo.findById(userid).orElse(null);
         if(user==null)
         {
            throw new UserNotFound("User " + userid + " not found");
         }
         else
         {
            return ResponseEntity.status(200).body(user.getCarts());
         }
    }
    public ResponseEntity<List<Order>> getOrder(int userid)
    {
      Users user = user_repo.findById(userid).orElse(null);
         if(user==null)
         {
            throw new UserNotFound("User " + userid + " not found");
         }
         else
         {
            return ResponseEntity.status(200).body(user.getOrders());
         }
    }
    public ResponseEntity<List<Payment>> getPayment(int userid)
    {
         Users user = user_repo.findById(userid).orElse(null);
         if(user==null)
         {
            throw new UserNotFound("User " + userid + " not found");
         }
         else
         {
            return ResponseEntity.status(200).body(user.getPayments());
         }
    }

    public ResponseEntity<String> Usersigin(LoginModal login) {
        Users user = user_repo.findByUseremail(login.getLoginemail());
        if(user==null)
        {
          throw new UserNotFound("user  not found");
        }
        else
        {
          try{
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(login.getLoginemail() , login.getLoginpassword());
            Authentication auth = auth_manager.authenticate(token);
            if(auth.isAuthenticated())
            {
                String userjwt = jwt_token.generateToken(login.getLoginemail());
                return ResponseEntity.status(200).body(userjwt);
            }
          }
          catch(Exception e)
          {
               return ResponseEntity.status(200).body("login failed");
          }

            return ResponseEntity.status(200).body("login failed");
        }
    }
    
 
}
