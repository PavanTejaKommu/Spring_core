package com.addres;

import org.springframework.stereotype.Component;

@Component
public class Adress {
	private int  roNo;
	private String street;
	private String city;
	
	
	public int getRoNo() {
		return roNo;
	}
	public void setRoNo(int roNo) {
		this.roNo = roNo;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Adress roNo=" + roNo + ", street=" + street + ", city=" + city + "";
	}
	
	
	

}
