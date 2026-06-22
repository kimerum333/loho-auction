package com.loho.auction.auth.application;

import com.loho.auction.auth.domain.EmailVerificationToken;
import com.loho.auction.auth.exception.AuthErrorCode;
import com.loho.auction.auth.infrastructure.JpaEmailVerificationTokenRepository;
import com.loho.auction.global.exception.BusinessException;
import com.loho.auction.member.domain.Member;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class EmailVerificationService {
    private final JpaEmailVerificationTokenRepository emailTokenRepo;
    public EmailVerificationService(JpaEmailVerificationTokenRepository emailTokenRepo){
        this.emailTokenRepo = emailTokenRepo;
    }

    @Transactional
    public void issue(Member member){
        EmailVerificationToken emailVerificationToken = EmailVerificationToken.create(
                member,
                UUID.randomUUID().toString(),
                LocalDateTime.now().plusMinutes(10)
        );
        emailTokenRepo.save(emailVerificationToken);
    }

    @Transactional
    public void verify(String token){
        EmailVerificationToken verificationToken = emailTokenRepo.findByToken(token)
                .orElseThrow(() -> new BusinessException(AuthErrorCode.INVALID_VERIFICATION_TOKEN));
        LocalDateTime now = LocalDateTime.now();

        if (verificationToken.isVerified()){
            throw new BusinessException(AuthErrorCode.USED_VERIFICATION_TOKEN);
        }
        if (verificationToken.isExpired(now)){
            throw new BusinessException(AuthErrorCode.EXPIRED_VERIFICATION_TOKEN);
        }
        verificationToken.verify(now);
        verificationToken.getMember().activate();
    }
}
