package com.vti.entity;

public class Employee extends User {
	private String pro_skill;

	public Employee(int id, String full_name, String email, String password, int project_id, String pro_skill) {
		super(id, full_name, email, password, project_id, Role.EMPLOYEE);
		this.pro_skill = pro_skill;
	}

	public String getPro_skill() {
		return pro_skill;
	}

	public void setPro_skill(String pro_skill) {
		this.pro_skill = pro_skill;
	}
}
