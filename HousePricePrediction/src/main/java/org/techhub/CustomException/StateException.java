package org.techhub.CustomException;

public class StateException extends RuntimeException {

	private static String message;

	public StateException(String message) {
		this.message = message;
	}

	public static String getErrorMessage() {
		return message;
	}

}
