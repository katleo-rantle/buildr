package org.katleo.buildr.shared.exceptions;

public class IllegalTenantStateException extends RuntimeException {

    public IllegalTenantStateException(String message){
        super(message);
    }
    public IllegalTenantStateException(String message, Throwable cause){
        super(message, cause);
    }
}
