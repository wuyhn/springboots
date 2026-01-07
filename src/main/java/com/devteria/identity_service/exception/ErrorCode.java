package com.devteria.identity_service.exception;

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999,"Uncategorized error"),
    INVALID_KEY(1001, "Uncategorized error"),
    USER_EXITED(1001, "User exited"),
    USERNAME_INVALID(1003,"Username must be least 3 character"),
    USERPASSWORD_INVALID (1004, "Password must be at least 8 character")
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
