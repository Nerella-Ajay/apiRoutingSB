package com.example.apirouting;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.*;
import com.example.apirouting.MyService;

@RestController
public class MyController{
    String value1 = MyService.a();
    String value2 = MyService.b();
    
    @GetMapping("/")
    public String getHomePage(){
        return value1;
    }
    
    @GetMapping("/about")
    public String getAboutPage(){
        return value2;
    }

}