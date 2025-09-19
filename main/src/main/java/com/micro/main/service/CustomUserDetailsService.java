package com.micro.main.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.micro.main.common.Utility;
import com.micro.main.entity.AppEntity;
import com.micro.main.repository.AppRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	AppRepository appRepo;

	@Override
	public UserDetails loadUserByUsername(String empNumber) throws UsernameNotFoundException {
	    AppEntity user = appRepo.findByEmpNumber(Utility.getParsedIntegerValue(empNumber));
	    if (user == null) {
	        throw new UsernameNotFoundException("User not found");
	    }

	    return new org.springframework.security.core.userdetails.User(
	    	    Utility.getParsedStringValue(user.getEmpNumber()),
	    	    user.getPassword(),
	    	    Collections.singletonList(new SimpleGrantedAuthority(user.getRole()))
	    	);

	}

}
