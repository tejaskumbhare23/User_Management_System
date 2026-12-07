package com.ums.model;

import java.io.Serializable;

public class User implements Serializable{

	private long uId;
	private String uName;
	private String address;
	private String mobileNo;
	private String adharNo;
	private String pancardNo;
	private String email;
	public long getuId() {
		return uId;
	}
	public void setuId(long uId) {
		this.uId = uId;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getAdharNo() {
		return adharNo;
	}
	public void setAdharNo(String adharNo) {
		this.adharNo = adharNo;
	}
	public String getPancardNo() {
		return pancardNo;
	}
	public void setPancardNo(String pancardNo) {
		this.pancardNo = pancardNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "User [uId=" + uId + ", uName=" + uName + ", address=" + address + ", mobileNo=" + mobileNo
				+ ", adharNo=" + adharNo + ", pancardNo=" + pancardNo + ", email=" + email + "]";
	}
	
	
	
}
