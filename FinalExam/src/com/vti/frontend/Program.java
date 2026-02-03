package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Program {
	public static void main(String[] args) throws FileNotFoundException, IOException {
		UserFunction userFunction = new UserFunction();
		try {
			userFunction.login();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
