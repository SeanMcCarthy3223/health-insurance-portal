package com.healthinsurance.exception;

/**
 * Custom exception for authentication failures.
 * This exception is thrown when authentication fails.
 */
public class AuthenticationException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Constructs a new AuthenticationException with null as its detail message.
     */
    public AuthenticationException() {
        super();
    }
    
    /**
     * Constructs a new AuthenticationException with the specified detail message.
     *
     * @param message the detail message
     */
    public AuthenticationException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new AuthenticationException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Constructs a new AuthenticationException with the specified cause.
     *
     * @param cause the cause
     */
    public AuthenticationException(Throwable cause) {
        super(cause);
    }
}
