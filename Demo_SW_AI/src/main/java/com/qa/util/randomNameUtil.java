package com.qa.util;

import java.security.SecureRandom;

public class randomNameUtil {

	private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	private static final SecureRandom RNG = new SecureRandom();

	public static String randomName(int length) {
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			sb.append(ALPHABET.charAt(RNG.nextInt(ALPHABET.length())));
		}
		return sb.toString();
	}

}
