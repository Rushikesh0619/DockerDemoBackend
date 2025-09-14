package com.endava.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.endava.booking.customResponse.ResponseHandler;
import com.endava.booking.dto.UserDto;
import com.endava.booking.entity.UserMaster;
import com.endava.booking.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping(value = "/saveUser")
    public ResponseEntity<String> saveUser(@Valid @RequestBody UserDto userDto) {
        userService.saveUser(userDto);
        return new ResponseEntity<>("User Saved", HttpStatus.OK);
    }

    @GetMapping(value = "/getAllUsers")
    public Page<UserMaster> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending
    ) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return userService.getAllUsers(pageable);
    }

    @GetMapping(value = "/getUser/{userName}")
    public ResponseEntity<UserMaster> getUserByUserName(@PathVariable String userName) {
        UserMaster user = userService.getUser(userName);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
    
    @PostMapping("/saveAll")
    public ResponseEntity<Object> saveUsers(@RequestBody List<UserDto> userDtos) {
        userService.saveUsers(userDtos);
        
        List<String> userNames = userDtos.stream().map(dto -> dto.getUserName()).toList();;
        
        
        return ResponseHandler.generateResponse("User saved", HttpStatus.OK, userNames, userNames.size());
    }
}
