package com.loho.auction.auth.infrastructure;

import com.loho.auction.auth.domain.EmailVerificationToken;
import com.loho.auction.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaEmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, Long> {
    Optional<EmailVerificationToken> findByToken(String token);
    Optional<EmailVerificationToken> findFirstByMemberOrderByCreatedAtDesc(Member member);
}
