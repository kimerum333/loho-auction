package com.loho.auction.member.application;

import com.loho.auction.auth.application.EmailVerificationService;
import com.loho.auction.global.exception.BusinessException;
import com.loho.auction.member.domain.Member;
import com.loho.auction.member.exception.MemberErrorCode;
import com.loho.auction.member.infrastructure.JpaMemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MemberService {
    private final PasswordEncoder passwordEncoder;
    private final JpaMemberRepository memberRepository;
    private final EmailVerificationService emailVerificationService;
    public MemberService(
            PasswordEncoder passwordEncoder,
            JpaMemberRepository memberRepository,
            EmailVerificationService emailVerificationService
    ){
        this.passwordEncoder = passwordEncoder;
        this.memberRepository = memberRepository;
        this.emailVerificationService = emailVerificationService;
    }

    @Transactional
    public void signUp(
            String email,
            String rawPassword,
            String nickname
    ){
        if (memberRepository.existsByEmail(email)){
            throw new BusinessException(MemberErrorCode.DUPLICATE_EMAIL);
        }
        if (memberRepository.existsByNickname(nickname)){
            throw new BusinessException(MemberErrorCode.DUPLICATE_NICKNAME);
        }
        Member member = Member.create(
            email,
            passwordEncoder.encode(rawPassword),
            nickname
        );
        Member savedMember = memberRepository.save(member);
        emailVerificationService.issue(savedMember);
    }

}
