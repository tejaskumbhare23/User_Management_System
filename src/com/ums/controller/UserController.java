package com.ums.controller;

import java.util.Scanner;

import com.ums.service.UserService;
import com.ums.service.UserServiceImpl;

public class UserController {

	public static void main(String[] args) {

		System.out.println("WELCOME TO USER-MANAGEMENT-SYSTEM");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		UserService us = new UserServiceImpl();
		UserServiceImpl.createFile();

		while (flag) {
			System.out.println("1.CREATE THE USER");
			System.out.println("2.DISPLAY USERS INFO");
			System.out.println("3.UPDATE USERS INFO");
			System.out.println("4.DELETE USERS INFO");
			System.out.println("5.EXIT");
			System.out.println("__________________________");
			System.out.println("ENTER YOUR CHOICE....");

			int choice = sc.nextInt();
			switch (choice) {

			case 1:
				us.createUser();
				break;

			case 2:
				us.displayUser();
				break;

			case 3:
				us.updateUserInfo();
				break;

			case 4:
				us.deleteUser();
				break;

			case 5:
				flag = false;
				break;

			default:
				System.out.println("ENTERED WRONG CHOICE ,PLZ ENTER CHOICES BETWEEN 1 TO 5 ONLY.....");
			}

		}

		System.out.println("THANK YOU FOR USING USER-MANAGEMENT-SYSTEM,DO VISIT AGAIN....");
		sc.close();
	}
}
