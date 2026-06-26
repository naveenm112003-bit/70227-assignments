package com.wip.view;

import java.util.Scanner;

import com.wip.controller.EmployeeController;

public class MainClass {

	public static void main(String[] args) {
		EmployeeController ec = new EmployeeController();

		Scanner sc = new Scanner(System.in);

		String continueChoice = null;

		do {
			System.out.println("Enter your choice:");
			System.out.println("1. Add Employee");
			System.out.println("2. View Employee");
			System.out.println("3. Get Employee by ID using Named Query");
			System.out.println("4. Get  Employee by ID using Criteria Query");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				ec.addEmployee();
				break;
			}
			case 2: {

				ec.viewEmployee();
				break;
			}
			case 3: {

				ec.getEmployeeById();
				break;
			}
			case 4: {

				ec.getEmpByIdUsingCriteria();
				break;
			}
			default: {
				System.out.println("Choose the right choice ....");
			}
			}
			System.out.println("Do u wanna to continue? Y or y");
			continueChoice = sc.next();
		} while (continueChoice.equals("Y") || continueChoice.equals("y"));

		System.out.println("Thanks for using the system...");
		System.exit(0);

	}

}