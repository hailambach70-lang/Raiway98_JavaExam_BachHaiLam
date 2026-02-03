package com.vti.backend.businesslayer;

import java.sql.SQLException;
import java.util.List;

import com.vti.entity.User;

public interface IUserService {
	List<User> getUserByProjectId(int projectId) throws SQLException, ClassNotFoundException;

	User login(String email, String password) throws ClassNotFoundException, SQLException;

	public Boolean createEmployee(String fullname, String email) throws ClassNotFoundException, SQLException;

	List<User> getUser() throws SQLException, ClassNotFoundException;

}
