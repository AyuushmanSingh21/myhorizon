package com.master.service.auth.exception;

import lombok.Getter;

import java.io.Serial;

@Getter
public class OAuth2Exception extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String errorCode;
    private final String description;

    public OAuth2Exception(String errorCode, String description) {
        super(description);
        this.errorCode = errorCode;
        this.description = description;
    }

    public OAuth2Exception(String errorCode, String description, Throwable cause) {
        super(description, cause);
        this.errorCode = errorCode;
        this.description = description;
    }
}