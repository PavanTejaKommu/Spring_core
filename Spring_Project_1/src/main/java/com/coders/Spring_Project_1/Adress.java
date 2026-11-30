package com.coders.Spring_Project_1;

public class Adress {
     private String roadNo;
     private String street;
     private String landmark;
     private String city;
     private String state;
     private String pincode;
     
     public Adress() {
     }
	 public Adress(String roadNo, String street, String landmark, String city, String state, String pincode) {
		super();
		this.roadNo = roadNo;
		this.street = street;
		this.landmark = landmark;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	 }

	 public String getRoadNo() {
		 return roadNo;
	 }

	 public void setRoadNo(String roadNo) {
		 this.roadNo = roadNo;
	 }

	 public String getStreet() {
		 return street;
	 }

	 public void setStreet(String street) {
		 this.street = street;
	 }

	 public String getLandmark() {
		 return landmark;
	 }

	 public void setLandmark(String landmark) {
		 this.landmark = landmark;
	 }

	 public String getCity() {
		 return city;
	 }

	 public void setCity(String city) {
		 this.city = city;
	 }

	 public String getState() {
		 return state;
	 }

	 public void setState(String state) {
		 this.state = state;
	 }

	 public String getPincode() {
		 return pincode;
	 }

	 public void setPincode(String pincode) {
		 this.pincode = pincode;
	 }
     
     
	 
     
  

}
