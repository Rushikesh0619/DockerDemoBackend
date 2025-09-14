package com.endava.booking.service.serviceImpl;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.endava.booking.dto.UserDto;
import com.endava.booking.entity.UserMaster;
import com.endava.booking.exception.UserNotFoundException;
import com.endava.booking.repository.UserRepository;
import com.endava.booking.service.UserService;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;

	@Override
	@Transactional
	public void saveUser(UserDto userDto) {
		UserMaster userMaster = new UserMaster();
		userMaster.setUserName(userDto.getUserName());
		userMaster.setPassword(userDto.getPassword());
		userMaster.setEmail(userDto.getEmail());
		
		userRepository.save(userMaster);
		
	}

	@Override
	public Page<UserMaster> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

	@Override
	public UserMaster getUser(String userName) {
		// TODO Auto-generated method stub
		UserMaster userMaster = Optional.ofNullable(userRepository.findUserByUserName(userName)).orElseThrow(()-> new UserNotFoundException("User not found with user name :"+userName)); 
		return userMaster;
	}
	
	@Override
    @Transactional
    public void saveUsers(List<UserDto> userDtos) {
        List<UserMaster> users = userDtos.stream().map(dto -> {
            UserMaster user = new UserMaster();
            user.setUserName(dto.getUserName());
            user.setPassword(dto.getPassword());
            user.setEmail(dto.getEmail());
            return user;
        }).collect(Collectors.toList());
        
        userRepository.saveAll(users);
    }
	
	
}
