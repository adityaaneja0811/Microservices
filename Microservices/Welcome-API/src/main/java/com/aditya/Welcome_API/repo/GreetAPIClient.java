package com.aditya.Welcome_API.repo;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="GREET-MICROSERVICE")
public interface GreetAPIClient {

    @GetMapping("/Greet")
    public String invokeGreetAPI();
}
