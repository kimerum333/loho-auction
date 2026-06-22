package com.loho.auction.auth.presentation.request;

public record EmailVerificationRequest(
        String emailVerificationToken
) {
}
