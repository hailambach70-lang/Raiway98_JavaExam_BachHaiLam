package com.vti.backend.presentationlayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.businesslayer.IUserService;
import com.vti.backend.businesslayer.UserService;
import com.vti.entity.User;

public class UserController {
	private IUserService userService;

	public UserController() throws FileNotFoundException, IOException {
		super();
		userService = new UserService();
	}

	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		return userService.login(email, password);
	}

	public List<User> getUserByProjectId(int projectId) throws SQLException, ClassNotFoundException {

		return userService.getUserByProjectId(projectId);
	}

	public Boolean createEmployee(String fullname, String email) throws ClassNotFoundException, SQLException {

		return userService.createEmployee(fullname, email);
	}

	public List<User> getUser() throws SQLException, ClassNotFoundException {

		return userService.getUser();
	}

}
