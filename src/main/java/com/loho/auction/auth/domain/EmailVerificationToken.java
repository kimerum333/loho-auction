package com.loho.auction.auth.domain;


import com.loho.auction.common.BaseTimeEntity;
import com.loho.auction.member.domain.Member;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_verification_tokens")
public class EmailVerificationToken extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column
    private LocalDateTime verifiedAt;

    public Member getMember() {
        return member;
    }

    public String getToken() {
        return token;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    protected EmailVerificationToken(){

    }

    private EmailVerificationToken(
            Member member,
            String token,
            LocalDateTime expiresAt
    ){
        this.member = member;
        this.token = token;
        this.expiresAt = expiresAt;
    }

    public static EmailVerificationToken create(
            Member member,
            String token,
            LocalDateTime expiresAt
    ){
        return new EmailVerificationToken(
                member,
                token,
                expiresAt
                );
    }
    public boolean isExpired(LocalDateTime now){
        return !now.isBefore(expiresAt);
    }
    public boolean isVerified(){
        return verifiedAt != null;
    }
    public void verify(LocalDateTime verifiedAt){
        this.verifiedAt = verifiedAt;
    }
}
