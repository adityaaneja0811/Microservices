package com.aditya.Welcome_API.controller;

import com.aditya.Welcome_API.repo.GreetAPIClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Welcome {

    @Autowired
    GreetAPIClient greetAPIClient;

    //For rest template
//RestTemplate restTemplate;

    @GetMapping("/welcome")
 public String welcomeAPI(){
       // String res = restTemplate.getForObject("http://localhost:8085/Greet", String.class);
        String res = greetAPIClient.invokeGreetAPI();
        return res+" Welcome ";
 }

}
