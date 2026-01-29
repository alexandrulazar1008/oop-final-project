package org.example.exceptions;

public class MissingIpAddressException extends Exception {
    public MissingIpAddressException(String message) {
        super(message);
    }
}