package com.vti.entity;

public class Manager extends User {
	private int exp_in_year;

	public Manager(int id, String full_name, String email, String password, int project_id, int exp_in_year) {
		super(id, full_name, email, password, project_id, Role.MANAGER);
		this.exp_in_year = exp_in_year;
	}

	public int getExp_in_year() {
		return exp_in_year;
	}

	public void setExp_in_year(int exp_in_year) {
		this.exp_in_year = exp_in_year;
	}
}
