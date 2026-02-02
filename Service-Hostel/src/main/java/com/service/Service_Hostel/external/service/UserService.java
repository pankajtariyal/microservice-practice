package com.service.Service_Hostel.external.service;

import com.service.Service_Hostel.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("SERVICE-USER")
public interface UserService {
    @GetMapping("user/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id);
}
