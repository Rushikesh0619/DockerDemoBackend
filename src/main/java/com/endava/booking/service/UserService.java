package com.endava.booking.service;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.endava.booking.dto.UserDto;
import com.endava.booking.entity.UserMaster;

public interface UserService {

	void saveUser(UserDto userDto);
	UserMaster getUser(String userName);
	Page<UserMaster> getAllUsers(Pageable pageable);
	void saveUsers(List<UserDto> userDtos);
}
