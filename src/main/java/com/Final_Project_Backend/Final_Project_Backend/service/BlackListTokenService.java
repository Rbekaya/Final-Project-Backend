package com.Final_Project_Backend.Final_Project_Backend.service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class BlackListTokenService {

	private final Set<String> loggedOutTokens = ConcurrentHashMap.newKeySet();

	public void blackList(String token) {
		loggedOutTokens.add(token);
	}

	public boolean isBlackListed(String token) {
		return loggedOutTokens.contains(token);
	}
}
