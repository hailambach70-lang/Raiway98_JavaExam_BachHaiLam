package com.vti.entity;

public class Admin extends User {
	public Admin(int id, String full_name, String email, String password) {
		super(id, full_name, email, password, 0, Role.ADMIN);
	}

}
