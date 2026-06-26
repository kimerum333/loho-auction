package com.loho.auction.auth.domain;

import com.loho.auction.common.BaseTimeEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="email_verification_mail_outbox")
public class EmailVerificationMailOutbox extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //mail infos

    @Column(nullable = false)
    private Long recipientId;

    @Column(nullable = false)
    private String recipientEmail;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private String body;

    // outbox infos

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private EmailVerificationMailOutboxStatus status;

    @Column(nullable = false)
    private int retryCount;

    @Column
    private LocalDateTime nextRetryAt;

    @Column
    private LocalDateTime sentAt;

    // constructors

    protected EmailVerificationMailOutbox(){}

    private EmailVerificationMailOutbox(Long recipientId, String recipientEmail, String subject, String body, EmailVerificationMailOutboxStatus status, int retryCount) {
        this.recipientId = recipientId;
        this.recipientEmail = recipientEmail;
        this.subject = subject;
        this.body = body;
        this.status = status;
        this.retryCount = retryCount;
    }

    //getters
    public Long getId() {
        return id;
    }

    public EmailVerificationMailOutboxStatus getStatus() {
        return status;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public LocalDateTime getNextRetryAt() {
        return nextRetryAt;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    //methods
    public static EmailVerificationMailOutbox create(
        Long recipientId,
        String recipientEmail,
        String subject,
        String body
    ){
        return new EmailVerificationMailOutbox(
                recipientId,
                recipientEmail,
                subject,
                body,
                EmailVerificationMailOutboxStatus.PENDING,
                0
        );
    }
}
