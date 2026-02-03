-- create database
DROP DATABASE IF EXISTS FinalTest;
CREATE DATABASE FinalTest;
USE FinalTest;

DROP TABLE IF EXISTS 	Projects;
CREATE TABLE IF NOT EXISTS Projects ( 	
	id 		INT PRIMARY KEY AUTO_INCREMENT,
	name 	VARCHAR(100) NOT NULL
);

DROP TABLE IF EXISTS 	Users;
CREATE TABLE IF NOT EXISTS Users ( 	
	id 			INT AUTO_INCREMENT PRIMARY KEY,
    full_name	VARCHAR(100) NOT NULL,
    email 		VARCHAR(100) NOT NULL UNIQUE,
    password 	VARCHAR(100) NOT NULL,
    exp_in_year INT DEFAULT NULL,
    pro_skill 	VARCHAR(50) DEFAULT NULL,
    project_id 	INT DEFAULT NULL,
    role 		ENUM('ADMIN', 'MANAGER', 'EMPLOYEE') NOT NULL,
    FOREIGN KEY (project_id) REFERENCES Projects(id)
);

INSERT INTO Users 	(	full_name, 						email, 								password, 		role) 
VALUES
					(	'Admin Bạch Hải Lâm', 			'adminbachhailam@vti.com.vn', 		'Admin123', 	'ADMIN'),
					(	'Super Admin Bạch Lâm Hải', 	'superadminbachlamhai@vti.com.vn',	'Superadmin123', 'ADMIN');

INSERT INTO Projects (name)	 
VALUES
					('User Management'),
					('Banking App'),
					('Employee Service'),
					('Mobile Calculator App'),
					('Inventory System'),
					('Inventory Management');

INSERT INTO Users 	(	full_name, 			email, 					password, 			exp_in_year, 		project_id, 	role) 
VALUES
					('Mai Quang Huy', 	'huy.quang@vti.com.vn', 	'Huy1234', 				8, 					1, 			'MANAGER'),
					('Trần Thị Trang',	'trang.tran@vti.com.vn', 	'Trang1234', 			5, 					2, 			'MANAGER'),
					('Phạm Anh Tú',		'tu.pham@vti.com.vn', 		'Tu12345', 				7, 					5, 			'MANAGER'),
					('Lê Hồng Hà', 		'ha.le@vti.com.vn', 		'Ha123', 				6, 					6, 			'MANAGER');
										 
INSERT INTO Users 	(full_name, 				email, 						password, 			pro_skill, 		project_id, 		role) 
VALUES
					('Nguyễn Thị Huyền',	'huyen.nguyen@vti.com.vn',  	'Huyen123', 		'Java',			 1, 				'EMPLOYEE'),
					('Đỗ Văn Hoa', 			'hoa.do@vti.com.vn', 	  		'Hoa1234', 			'SQL', 			 1, 				'EMPLOYEE'),
					('Lê Thị Úc', 			'uc.le@vti.com.vn', 	  		'Uc1234', 			'Tester', 		 2, 				'EMPLOYEE'),
					('Trương Anh Đức', 		'duc.truong@vti.com.vn',  		'Duc124', 			'Frontend', 	 3, 				'EMPLOYEE'),
					('Phạm Thị Quỳnh', 		'quynh.pham@vti.com.vn', 	  	'Quynh123',         'Dev',			 2, 				'EMPLOYEE'),
					('Ngô Hải Anh', 		'anh.ngo@vti.com.vn', 	  		'Anh1243', 			'Tester', 		 3, 				'EMPLOYEE');