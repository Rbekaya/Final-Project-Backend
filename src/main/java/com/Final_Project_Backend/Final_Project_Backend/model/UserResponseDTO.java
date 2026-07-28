package com.Final_Project_Backend.Final_Project_Backend.model;

public class UserResponseDTO {

	String firstName;
	String lastName;
	String userName;
	String email;
	String phone;
	String address;

	public UserResponseDTO() {}

	public UserResponseDTO(
		String firstName,
		String lastName,
		String userName,
		String email,
		String phone,
		String address
	) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.userName = userName;
		this.email = email;
		this.phone = phone;
		this.address = address;
	}

	public UserResponseDTO(String username) {
		this.userName = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getUserName() {
		return userName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public String getAddress() {
		return address;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setAddress(String address) {
		this.address = address;
	}
}
