package com.ghaith.users.service;

import java.util.List;

import com.ghaith.users.entities.Role;
import com.ghaith.users.entities.User;
import com.ghaith.users.service.register.RegistrationRequest;
public interface UserService {
	User saveUser(User user);
	User findUserByUsername (String username);
	Role addRole(Role role);
	User addRoleToUser(String username, String rolename);
	List<User> findAllUsers();
	
	User registerUser(RegistrationRequest request);
	public void sendEmailUser(User u, String code);
	public User validateToken(String code);
}

