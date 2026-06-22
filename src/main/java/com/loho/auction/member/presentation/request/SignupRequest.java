package com.loho.auction.member.presentation.request;

public record SignupRequest(
        String email,
        String password,
        String nickname
) {
}
