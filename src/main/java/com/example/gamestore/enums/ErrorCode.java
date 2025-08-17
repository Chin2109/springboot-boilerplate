package com.example.gamestore.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter

public enum ErrorCode {
    UNCATEGORIZED_ERROR(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_EXISTED(1001, "User already existed", HttpStatus.BAD_REQUEST),
    INVALID_MESSAGEKEY(2000, "Invalid message key", HttpStatus.BAD_REQUEST),
    INVALID_PASSWORD(2001, "Password has to be...", HttpStatus.BAD_REQUEST),
    INVALID_NAME(2002, "Invalid name size", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL(2003, "Invalid email address", HttpStatus.BAD_REQUEST),
    INVALID_DOB(2008, "Invalid date of birth. User must be older than 18", HttpStatus.BAD_REQUEST),
    INVALID_USER(2004, "Invalid user", HttpStatus.BAD_REQUEST),
    WRONG_PASSWORD(2005, "Wrong password", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(2006, "Unauthenticated, chua login ma doi coi ha", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(2007, "This user has no permission, bisn", HttpStatus.FORBIDDEN),
    ;

    private int code;
    private String message;
    private HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }
}
