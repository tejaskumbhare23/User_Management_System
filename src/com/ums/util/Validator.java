package com.ums.util;

import java.util.Scanner;

public class Validator {

	public static long getUserId() {
//		System.out.println("ENTER USER ID :");
		long uId = (long) (Math.random() * Math.pow(10, 3));
		return uId;
	}

	public static String validateName() {
		while (true) {
			System.out.println("ENTER USER NAME :");
			 Scanner sc = new Scanner(System.in);
			String name = sc.nextLine();
			String str = "[A-Z a-z]+";
			if (name.matches(str)) {
				return name;
			}
			System.out.println("INVALID NAME PLZ ENTER IN CHARACTER...");
		}
	}

	public static String MobileNo() {

		while (true) {
			System.out.println("ENTER USER MOBILE-NO :");
			 Scanner sc = new Scanner(System.in);
			String mNo = sc.next();
			String str = "[6-9]{1}[0-9]{9}";
			if (mNo.matches(str)) {
				return mNo;
			}
			System.out.println("INVALID MOBILE NUMBER...");

		}
	}

	public static String validateAddhar() {
		while (true) {
			System.out.println("ENTER USER ADDHARCARD-NO :");
			 Scanner sc = new Scanner(System.in);
			String aadhar = sc.next();
			String str = "[2-9]{1}[0-9]{3}[0-9]{4}[0-9]{4}";
			if (aadhar.matches(str)) {
				return aadhar;
			}
			System.out.println("INVALID AADHAAR NUMBER...");
		}
	}

	public static String validatePan() {
		while (true) {
			System.out.println("ENTER USER PANCARD-NO :");
			 Scanner sc = new Scanner(System.in);
			String pan = sc.next();
			String str = "[A-Z]{5}[0-9]{4}[A-Z]{1}";
			if (pan.matches(str)) {
				return pan;
			}
			System.out.println("INVALID PANCARD NUMBER...");
		}
	}
	
	public static String validateEmail() {
		while(true) {
			 Scanner sc = new Scanner(System.in);
			System.out.println("ENTER USER EMAIL :");
			String email=sc.next();
			String str = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
			if(email.matches(str)) {
				return email;
				
			}System.out.println("INVALID EMAIL.....");
		}
	}
}
