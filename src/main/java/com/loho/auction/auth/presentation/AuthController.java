package com.loho.auction.auth.presentation;

import com.loho.auction.auth.application.EmailVerificationService;
import com.loho.auction.auth.presentation.request.EmailVerificationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final EmailVerificationService emailVerificationService;

    public AuthController(
        EmailVerificationService emailVerificationService
    ){
        this.emailVerificationService = emailVerificationService;
    }

    @PostMapping("/email-verifications")
    @ResponseStatus(HttpStatus.OK)
    public void verify(
        @RequestBody EmailVerificationRequest emailVerificationRequest
    ){
        emailVerificationService.verify(
                emailVerificationRequest.emailVerificationToken()
        );
    }


}
