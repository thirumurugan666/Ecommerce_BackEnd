package com.ecommerce.ecombackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.exception.ProductNotFound;
import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Admin;
import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.repository.AdminRepo;
import com.ecommerce.ecombackend.repository.ProductRepo;

@Service
public class ProductService {
    @Autowired
    private ProductRepo product_repo;
    @Autowired
    private AdminRepo admin_repo;
    public ResponseEntity<String> addProduct(Product product, int id) 
    {
       Admin admin = admin_repo.findById(id).orElse(null);
       if(admin==null)
       {
          throw new UserNotFound("Admin Not Found");
       }
       else
       {
            product.setAdmin(admin);
            admin.getProducts().add(product);
            product_repo.save(product);
            return ResponseEntity.status(201).body("Product added....");
       }
       

    }
    
    public ResponseEntity<String> update(Product product) 
    {

        Product temProduct = product_repo.findById(product.getProductid()).orElse(null);
        if(temProduct==null)
        {
            throw new ProductNotFound("Product" + product.getProductid() +"Not Found");
        }
        else
        {
        temProduct.setProductname(product.getProductname());
        temProduct.setProductprice(product.getProductprice());
        temProduct.setProductstock(product.getProductstock());
        product_repo.save(temProduct);
        return ResponseEntity.status(201).body("updated...");
        }
    }
    public ResponseEntity<String> delete(int id) {
       Product temProduct = product_repo.findById(id).orElse(null);
       if(temProduct==null)
       {
          throw new ProductNotFound("Product" +id +"Not Found");
       }
       else
       {
        product_repo.deleteById(id);
        return  ResponseEntity.status(204).body("Deleted....");
       }
    }
    public List<Product> allProduct() 
    {
        return product_repo.findAll();
    }

}
