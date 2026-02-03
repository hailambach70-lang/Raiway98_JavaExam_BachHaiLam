package com.vti.backend.businesslayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.datalayer.IUserRepository;
import com.vti.backend.datalayer.UserRepository;
import com.vti.entity.User;

public class UserService implements IUserService {

	private IUserRepository userRepository;

	public UserService() throws FileNotFoundException, IOException {
		userRepository = new UserRepository();
	}

	@Override
	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		return userRepository.login(email, password);
	}

	@Override
	public List<User> getUserByProjectId(int projectId) throws SQLException, ClassNotFoundException {
		return userRepository.getUserByProjectId(projectId);
	}

	@Override
	public Boolean createEmployee(String fullname, String email) throws ClassNotFoundException, SQLException {

		return userRepository.createEmployee(fullname, email);
	}

	@Override
	public List<User> getUser() throws SQLException, ClassNotFoundException {
		return userRepository.getUser();
	}
}