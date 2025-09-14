package com.endava.booking.scheduler;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.endava.booking.entity.UserMaster;
import com.endava.booking.repository.UserRepository;

@Component
public class Scheduler {
	
	@Autowired
	private UserRepository userRepository;

	 @Scheduled(fixedRate = 2000) public void scheduleTask()
	    {

		 List<UserMaster> useMatsers = userRepository.findAll();
	        SimpleDateFormat dateFormat = new SimpleDateFormat(
	            "dd-MM-yyyy HH:mm:ss.SSS");

	        String strDate = dateFormat.format(new Date());

	        System.out.println(
	            "Fixed rate Scheduler: Task running at - "
	            + strDate+" Current User count :"+useMatsers.size());
	    }
}
