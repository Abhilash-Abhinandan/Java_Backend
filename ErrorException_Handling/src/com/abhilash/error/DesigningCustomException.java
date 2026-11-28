package com.abhilash.error;

public class DesigningCustomException {

}

// Complete way to write custom exception
class OrderRepositoryException extends RuntimeException {
	public OrderRepositoryException(String message) {
		super(message);
	}
	
	public OrderRepositoryException(Throwable cause) {
		super(cause);
	}
	
	public OrderRepositoryException(String message, Throwable cause) {
		super(message, cause);
	}
		
}
