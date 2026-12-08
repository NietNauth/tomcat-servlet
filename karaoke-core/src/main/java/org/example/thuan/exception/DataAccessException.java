package org.example.thuan.exception;

public class DataAccessException extends RuntimeException {

    public DataAccessException(Throwable cause) {
        super(cause.getMessage(), cause);
    }
}
