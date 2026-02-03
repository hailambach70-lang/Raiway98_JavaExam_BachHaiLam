package com.vti.backend.datalayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Admin;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.Role;
import com.vti.entity.User;
import com.vti.utils.JdbcUtils;

public class UserRepository implements IUserRepository {
	private JdbcUtils jdbcUtils;

	public UserRepository() throws FileNotFoundException, IOException {
		jdbcUtils = new JdbcUtils();
	}

	@Override
	public User login(String email, String password) throws ClassNotFoundException, SQLException {
		String sql = "SELECT * FROM Users WHERE email = ? AND password = ?";
		PreparedStatement preparedStatement = jdbcUtils.createPrepareStatement(sql);
		preparedStatement.setString(1, email);
		preparedStatement.setString(2, password);
		ResultSet resultSet = preparedStatement.executeQuery();

		if (resultSet.next()) {
			Role role = Role.valueOf(resultSet.getString("role"));
			switch (role) {
			case ADMIN:
				Admin admin = new Admin(resultSet.getInt("id"), resultSet.getString("full_name"), email, password);
				return admin;

			case MANAGER:
				Manager manager = new Manager(resultSet.getInt("id"), resultSet.getString("full_name"), email, password,
						resultSet.getInt("project_id"), resultSet.getInt("exp_in_year"));
				return manager;

			case EMPLOYEE:
				Employee employee = new Employee(resultSet.getInt("id"), resultSet.getString("full_name"), email,
						password, resultSet.getInt("project_id"), resultSet.getString("pro_skill"));
				return employee;
			}
		}

		return null;
	}

	@Override
	public List<User> getUserByProjectId(int projectId) throws SQLException, ClassNotFoundException {
		List<User> listUsers = new ArrayList<>();
		String sql = "SELECT * FROM Users WHERE project_id = ?";
		PreparedStatement preparedStatement = jdbcUtils.createPrepareStatement(sql);
		preparedStatement.setInt(1, projectId);
		ResultSet resultSet = preparedStatement.executeQuery();
		while (resultSet.next()) {
			Role role = Role.valueOf(resultSet.getString("role"));
			switch (role) {
			case ADMIN:
				Admin admin = new Admin(resultSet.getInt("id"), resultSet.getString("full_name"),
						resultSet.getString("email"), resultSet.getString("password"));
				listUsers.add(admin);
				break;

			case MANAGER:
				Manager manager = new Manager(resultSet.getInt("id"), resultSet.getString("full_name"),
						resultSet.getString("email"), resultSet.getString("password"), resultSet.getInt("project_id"),
						resultSet.getInt("exp_in_year"));
				listUsers.add(manager);
				break;

			case EMPLOYEE:
				Employee employee = new Employee(resultSet.getInt("id"), resultSet.getString("full_name"),
						resultSet.getString("email"), resultSet.getString("password"), resultSet.getInt("project_id"),
						resultSet.getString("pro_skill"));
				listUsers.add(employee);
				break;
			}
		}

		return listUsers;
	}

	@Override
	public Boolean createEmployee(String fullname, String email) throws ClassNotFoundException, SQLException {
		String sql = "INSERT INTO users (full_name, email, password, role) VALUES (?, ?, ?, ?);";
		PreparedStatement preStatement = jdbcUtils.createPrepareStatement(sql);
		preStatement.setString(1, fullname);
		preStatement.setString(2, email);
		preStatement.setString(3, "123456");
		preStatement.setString(4, Role.EMPLOYEE.toString());

		int result = preStatement.executeUpdate();
		if (result == 1) {
			jdbcUtils.disConnection();
			return true;
		} else {
			jdbcUtils.disConnection();
			return false;
		}
	}

	@Override
	public List<User> getUser() throws SQLException, ClassNotFoundException {
		List<User> listUsers2 = new ArrayList<>();
		String sql = "SELECT * FROM Users ORDER BY id";
		ResultSet resultSet = jdbcUtils.executeQuery(sql);

		while (resultSet.next()) {
			User user = new User(resultSet.getInt("id"), resultSet.getString("full_name"), resultSet.getString("email"),
					resultSet.getString("password"), resultSet.getInt("project_id"),
					Role.valueOf(resultSet.getString("role")));
			listUsers2.add(user);
		}
		return listUsers2;
	}
}
