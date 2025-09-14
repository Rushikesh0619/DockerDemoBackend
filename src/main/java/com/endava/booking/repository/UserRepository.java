package com.endava.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.booking.entity.UserMaster;

@Repository
public interface UserRepository extends JpaRepository<UserMaster, Long>{

	UserMaster findUserByUserName(String userName);
}
