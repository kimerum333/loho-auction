package com.loho.auction.member.exception;

import com.loho.auction.global.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public enum MemberErrorCode implements ErrorCode {

    DUPLICATE_EMAIL(
            HttpStatus.CONFLICT,
            "MEMBER_001",
            "이미 사용 중인 이메일입니다."
    ),
    DUPLICATE_NICKNAME(
            HttpStatus.CONFLICT,
            "MEMBER_002",
            "이미 사용 중인 닉네임입니다."
    );


    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    MemberErrorCode(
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
    public String getCode(){
        return code;
    }
    @Override
    public String getMessage(){
        return message;
    }

}
