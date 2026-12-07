package com.ums.service;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;

import javax.security.auth.login.AccountException;

import com.ums.model.User;
import com.ums.util.Constant;
import com.ums.util.Validator;

public class UserServiceImpl implements UserService {

	Scanner sc = new Scanner(System.in);
	User[] user = new User[Constant.maxSize];
	boolean isCreated = true;
	static FileOutputStream outputStream;

	public static void createFile() {
		try {
			outputStream = new FileOutputStream("USER_DETAILS.txt");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void createUser() {

		System.out.println("ENTER HOW MANY USER DO YOU WANT TO SAVE !!");
		int n = sc.nextInt();
		sc.nextLine();

		if (n < Constant.maxSize) {

			for (int i = 0; i < n; i++) {
				User us = new User();

//			System.out.println("ENTER USER ID :");
				us.setuId(Validator.getUserId());

//			System.out.println("ENTER USER NAME :");
				us.setuName(Validator.validateName());

				System.out.println("ENTER USER ADDRESS :");
				String address = sc.next();
				us.setAddress(address);

//			System.out.println("ENTER USER MOBILE-NO :");
				us.setMobileNo(Validator.MobileNo());

//			System.out.println("ENTER USER ADDHARCARD-NO :");
				us.setAdharNo(Validator.validateAddhar());

//			System.out.println("ENTER USER PANCARD-NO :");
				us.setPancardNo(Validator.validatePan());

//			System.out.println("ENTER USER EMAIL :");
				us.setEmail(Validator.validateEmail());

				user[i] = us;

				System.out.println(i + 1 + " User added...");

				System.out.println("USER ID : " + us.getuId());

				// serialization
				try {
					ObjectOutputStream stream = new ObjectOutputStream(outputStream);
					stream.writeObject(us);
					System.out.println("USER ADDED TO TXT FILE");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.println("USERS ADDED SUCCESSFULLY...");
		} else {
			System.out.println(
					"STORAGE FULL !! CANT ADD MORE USERS ,YOU CAN ADD UPTO ONLY " + Constant.maxSize + " users");
		}

	}

	@Override
	public void displayUser() {

		System.out.println("ENTER USER ID :");
		long id = sc.nextLong();
		boolean isFound = false;
		for (User u : user) {
			if (u != null && id == u.getuId()) {
				System.out.println(u);
				isFound = true;
			}
		}

		if (!isFound) {
			System.out.println("INVALID USER ID....");
		}

	}

	@Override
	public void updateUserInfo() {

		if (isCreated == true) {
			System.out.println("ENTER USER ID :");
			long id = sc.nextLong();
			boolean isFound = false;
			for (User u : user) {
				if (u != null && id == u.getuId()) {
					isFound = true;

					System.out.println("1.Update Name");
					System.out.println("2.Update Address");
					System.out.println("3.Update MobileNo");
					System.out.println("4.Update Aadhar No");
					System.out.println("5.Update Email");
					System.out.println("6.Exit");
					System.out.println("________________________");
					System.out.println("________________________");
					System.out.println("Enter Your Choice to Update Info:");

					int choice = sc.nextInt();

					switch (choice) {
					case 1:
						System.out.println("Current Name :" + u.getuName());
						u.setuName(Validator.validateName());
						System.out.println("User Name Changed to " + u.getuName());
						break;

					case 2:
						System.out.println("Current Address :" + u.getAddress());
						System.out.println("Enter New Address :");
						u.setAddress(sc.next());
						System.out.println("User Address Changed to " + u.getAddress());
						break;

					case 3:
						System.out.println("Current MobileNo :" + u.getMobileNo());
						u.setMobileNo(Validator.MobileNo());
						System.out.println("User MobileNo Changed to " + u.getMobileNo());
						break;

					case 4:
						System.out.println("Current AadharNo :" + u.getAdharNo());
						u.setAdharNo(Validator.validateAddhar());
						System.out.println("User AadharNo Changed to " + u.getAdharNo());
						break;

					case 5:
						System.out.println("Current Email :" + u.getEmail());
						u.setEmail(Validator.validateEmail());
						System.out.println("User Email Changed to " + u.getEmail());
						break;

					case 6:
						System.out.println("THANKS FOR UPDATING DETIALS !!...");
						break;

					default:
						System.out.println("Invalid Choice plz Enter Correct Choice");
						break;
					}
				}
			}
			if (!isFound) {
				System.out.println("INVALID USER ID....");

			}
		} else {
			System.out.println("You Havent Added User yet,First Add the User To Access the Features...");

		}
	}

	@Override
	public void deleteUser() {

		if (isCreated == true) {
			System.out.println("ENTER USER ID TO DELETE USER:");
			long id = sc.nextLong();
			boolean isFound = false;

			for (int i = 0; i < Constant.maxSize; i++) {

				if (user[i] != null && id == user[i].getuId()) {
					user[i] = null;
					isFound = true;
					System.out.println("USER DELETED SUCCESSFULLY...");
				}
			}
			if (!isFound) {
				System.out.println("INVALID USER ID....");

			}
		} else {
			System.out.println("You Havent Added User yet,First Add the User To Access the Features...");

		}

	}

}
