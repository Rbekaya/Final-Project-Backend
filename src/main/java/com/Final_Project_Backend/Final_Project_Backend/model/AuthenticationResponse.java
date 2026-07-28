package com.Final_Project_Backend.Final_Project_Backend.model;

public class AuthenticationResponse {

	private String token;
	private String userName;

	public AuthenticationResponse() {}

	public AuthenticationResponse(String token, String userName) {
		this.token = token;
		this.userName = userName;
	}

    public AuthenticationResponse(String s) {
    }

    public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
}
