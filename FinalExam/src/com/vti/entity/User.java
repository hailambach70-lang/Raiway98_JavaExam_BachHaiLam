package com.vti.entity;

public class User {
	private int id;
	private String full_name;
	private String email;
	private String password;
	private int project_id;
	private Role role;

	public User(int id, String full_name, String email, String password, int project_id, Role role) {
		this.id = id;
		this.full_name = full_name;
		this.email = email;
		this.password = password;
		this.project_id = project_id;
		this.role = role;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFull_name() {
		return full_name;
	}

	public void setFull_name(String full_name) {
		this.full_name = full_name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getProject_id() {
		return project_id;
	}

	public void setProject_id(int project_id) {
		this.project_id = project_id;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

}