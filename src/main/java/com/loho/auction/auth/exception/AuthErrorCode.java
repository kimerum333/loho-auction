package com.loho.auction.auth.exception;

import com.loho.auction.global.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum AuthErrorCode implements ErrorCode {
    INVALID_VERIFICATION_TOKEN(
        HttpStatus.BAD_REQUEST,
        "AUTH_001",
        "유효하지 않은 회원가입 이메일 인증 토큰입니다."
    ),
    USED_VERIFICATION_TOKEN(
        HttpStatus.CONFLICT,
        "AUTH_002",
        "이미 사용된 회원가입 이메일 인증 토큰입니다."
    ),
    EXPIRED_VERIFICATION_TOKEN(
        HttpStatus.GONE,
        "AUTH_003",
        "만료된 회원가입 이메일 인증 토큰입니다."
    )
    ;

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    AuthErrorCode(
            HttpStatus httpStatus,
            String code,
            String message
    ){
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }
    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
    @Override
    public String getCode() {
        return code;
    }
    @Override
    public String getMessage() {
        return message;
    }
}
