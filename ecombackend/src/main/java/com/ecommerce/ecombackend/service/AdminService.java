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

import com.ecommerce.ecombackend.Dto.AdminDto;
import com.ecommerce.ecombackend.Dto.LoginModal;
import com.ecommerce.ecombackend.exception.UserAlreadyExsist;
import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Admin;
import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.repository.AdminRepo;

@Service
public class AdminService {
    @Autowired
    private AdminRepo admin_repo;
    @Autowired
    private ModelMapper modelmapper;
    @Autowired
    private AuthenticationManager auth_manager;
    @Autowired
    private JwtToken jwt_token;
      public ResponseEntity<String> addAdmin(Admin admin)
      {
           Admin exsistadmin = admin_repo.findByAdminemail(admin.getAdminemail());
          if(exsistadmin!=null)
          {
              throw new UserAlreadyExsist("Admin Already exsist");
          }
          else
          {
             admin.setAdminpassword(new BCryptPasswordEncoder().encode(admin.getAdminpassword()));
              admin_repo.save(admin); 
              
              return ResponseEntity.status(201).body("Admin created...");
          }
      }
      
      public ResponseEntity<String> updateAdmin(Admin admin) 
      {
        Admin exadmin = admin_repo.findById(admin.getAdminid()).orElse(null);
          if(exadmin==null)
          {
              throw new UserNotFound("Admin not found");
          }
          else
          {
              exadmin.setAdminpassword(new BCryptPasswordEncoder().encode(exadmin.getAdminpassword()));
              admin_repo.save(admin);
              return ResponseEntity.status(200).body("Admin Updated...");
          }
      }
      public ResponseEntity<String> deleteAdmin(int id) 
      {
          Admin admin = admin_repo.findById(id).orElse(null);
          if(admin==null)
          {
              throw new UserNotFound("Admin not found");
          }
          else
          {
            admin_repo.deleteById(id);
            return ResponseEntity.status(204).body("Admin deleted...");
          }
      }
      public List<Admin> allAdmin() 
      {
          return admin_repo.findAll();
      }

      public ResponseEntity<Object> getAdmin(int adminid) {
         Admin admin = admin_repo.findById(adminid).orElse(null);
         if(admin==null)
         {
            throw new UserNotFound("Admin " + adminid +" not found");
         }
         else
         {
            AdminDto admindto = modelmapper.map(admin , AdminDto.class);
            return ResponseEntity.status(200).body(admindto);
         }
      }
      public ResponseEntity<List<Product>>getProduct(int adminid)
      {
            Admin admin = admin_repo.findById(adminid).orElse(null);
            if(admin==null)
            {
                throw new UserNotFound("Admin " + adminid  + " not found");
            }
            else
            {
                return ResponseEntity.status(200).body(admin.getProducts());
            }
      }

      public ResponseEntity<Object> adminsignin(LoginModal login) 
      {
        Admin admin = admin_repo.findByAdminemail(login.getLoginemail());
        
        if(admin==null)
        {
            throw new UserNotFound("User not found");

        }
        else
        {
            try{
                
                
                     UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(login.getLoginemail(),login.getLoginpassword());
                     Authentication auth = auth_manager.authenticate(token);
                    if(auth.isAuthenticated())
                    {
                       
                        String adminjwt = jwt_token.generateToken(login.getLoginemail());
                        System.out.print(adminjwt);
                        return ResponseEntity.status(200).body(adminjwt);
                    }
                
               }
               catch(Exception e){
                      return ResponseEntity.status(404).body("user not found");
               }
                return ResponseEntity.status(404).body("user not found");
               
            
        }

     }
    }

