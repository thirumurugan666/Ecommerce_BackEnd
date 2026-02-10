package com.ecommerce.ecombackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.model.Order;


@Service

public class EmailService {
    @Autowired
    private JavaMailSender javamailsender;
    public String sendEmail(Order order)
    {
        try
        {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(order.getUser().getUseremail());
            message.setSubject("Order Details");
            message.setText(
                "Product name :" + order.getOrdername() + "\n" + 
                "Product Price :" + order.getTotalprice() + "\n" +
                "Product Quantity" + order.getTotalquantity() + "\n" +
                "Order Date" + order.getOrderdate());
            javamailsender.send(message);
            return "sucessfully sent";
            
           

        }
        catch(Exception e)
        {
            return "Failed to sent";
        }
              
    } 
    
}
