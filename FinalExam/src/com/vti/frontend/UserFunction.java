package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.presentationlayer.UserController;
import com.vti.entity.Employee;
import com.vti.entity.Manager;
import com.vti.entity.User;
import com.vti.utils.ScannerUtils;

public class UserFunction {
	private UserController userController;

	public UserFunction() throws FileNotFoundException, IOException {
		super();
		userController = new UserController();
	}

	public void login() throws Exception {

		while (true) {
			System.out.println("===== LOGIN =====");
			System.out.println("Mời bạn nhập vào Email: ");
			String email = ScannerUtils.inputEmail();
			System.out.println("Mời bạn nhập vào Password: ");
			String password = ScannerUtils.inputPassword();

			User user = userController.login(email, password);

			if (user == null) {
				System.err.println("Sai Email hoặc Password!\n");
			} else {
				System.out.println("===== Đăng nhập thành công =====");
				System.out.println("Chào mừng " + user.getFull_name());
				switch (user.getRole().toString()) {
				case "MANAGER":
					Manager manager = (Manager) user;
					System.out.println("Role: MANAGER");
					System.out.println("Số năm kinh nghiệm: " + manager.getExp_in_year());
					managerMenu();
					break;

				case "EMPLOYEE":
					Employee employee = (Employee) user;
					System.out.println("Role: EMPLOYEE");
					System.out.println("Kỹ năng chuyên môn " + employee.getPro_skill());
					employeeMenu();
					break;

				case "ADMIN":
					System.out.println("Role: ADMIN");
					adminMenu();
					break;

				default:
					System.out.println("Thông tin không chính xác.");
				}

			}
		}
	}

	private void adminMenu() throws ClassNotFoundException, SQLException {
		while (true) {
			System.out.println("------MỜI BẠN CHỌN CHỨC NĂNG------");
			String leftAlignFormat = "| %-77s |%n";
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format("|                             Choose please                                     |%n");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Tạo mới Employee");
			System.out.format(leftAlignFormat, "0. Thoát");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			int choice = ScannerUtils.inputInt();
			System.out.println("Mời bạn nhập vào Fullname của Employee ");
			String fullname = ScannerUtils.inputString();
			System.out.println("Mời bạn nhập vào Email của Employee ");
			String email = ScannerUtils.inputEmail();

			Boolean result = userController.createEmployee(fullname, email);
			if (result) {
				System.out.println("TẠO MỚI THÀNH CÔNG");
				List<User> listUsers2 = userController.getUser();

				String leftAlignFormat1 = "| %-2d | %-25s | %-21s |%n";
				System.out.format("+----+---------------------------+-----------------------+%n");
				System.out.format("|ID  | Email                     |   FullName            |%n");
				System.out.format("+----+---------------------------+-----------------------+%n");

				for (User user : listUsers2) {
					System.out.format(leftAlignFormat1, user.getId(), user.getEmail(), user.getFull_name());
				}
				System.out.format("+----+---------------------------+-----------------------+%n");

			} else {
				System.out.println("TẠO MỚI KHÔNG THÀNH CÔNG THÀNH CÔNG");

			}
		}
	}

	private void managerMenu() throws Exception {
		while (true) {
			System.out.println("------MỜI BẠN CHỌN CHỨC NĂNG------");
			String leftAlignFormat = "| %-77s |%n";
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format("|                             Choose please                                     |%n");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Tìm thành viên của Project theo ID");
			System.out.format(leftAlignFormat, "0. Thoát");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			int choice = ScannerUtils.inputInt();
			if (choice == 1) {
				System.out.println("Mời bạn nhập ID của Project: ");
				int projectId = ScannerUtils.inputIntPositive();
				List<User> listUsers = userController.getUserByProjectId(projectId);

				String leftAlignFormat1 = "| %-2d | %-25s | %-21s |%n";
				System.out.format("+----+---------------------------+-----------------------+%n");
				System.out.format("|ID  | Email                     |   FullName            |%n");
				System.out.format("+----+---------------------------+-----------------------+%n");

				for (User user : listUsers) {
					System.out.format(leftAlignFormat1, user.getId(), user.getEmail(), user.getFull_name());
				}
				System.out.format("+----+---------------------------+-----------------------+%n");
			}

			else {
				return;
			}
		}
	}

	private void employeeMenu() throws Exception {
		while (true) {
			System.out.println("------MỜI BẠN CHỌN CHỨC NĂNG------");
			String leftAlignFormat = "| %-77s |%n";
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format("|                             Choose please                                     |%n");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Tìm thành viên của Project theo ID");
			System.out.format(leftAlignFormat, "0. Thoát");
			System.out.format("+-------------------------------------------------------------------------------+%n");
			int choice = ScannerUtils.inputInt();
			if (choice == 1) {
				System.out.println("Mời bạn nhập ID của Project: ");
				int projectId = ScannerUtils.inputIntPositive();
				List<User> listUsers = userController.getUserByProjectId(projectId);

				String leftAlignFormat1 = "| %-2d | %-25s | %-21s |%n";
				System.out.format("+----+---------------------------+-----------------------+%n");
				System.out.format("|ID  | Email                     |   FullName            |%n");
				System.out.format("+----+---------------------------+-----------------------+%n");

				for (User user : listUsers) {
					System.out.format(leftAlignFormat1, user.getId(), user.getEmail(), user.getFull_name());
				}
				System.out.format("+----+---------------------------+-----------------------+%n");
			} else {
				return;
			}
		}
	}

}
