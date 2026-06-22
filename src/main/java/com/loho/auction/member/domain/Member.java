package com.loho.auction.member.domain;

import com.loho.auction.common.BaseTimeEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "members")
public class Member extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String nickname;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberRole memberRole;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberStatus memberStatus;


    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getEncodedPassword() {
        return password;
    }

    public String getNickname() {
        return nickname;
    }

    public MemberRole getMemberRole() {
        return memberRole;
    }

    public MemberStatus getMemberStatus() {
        return memberStatus;
    }


    protected Member(){
    }

    private Member(
            String email,
            String password,
            String nickname,
            MemberRole memberRole,
            MemberStatus memberStatus
    ){
        this.email = email;
        this.password = password;
        this.nickname = nickname;
        this.memberRole = memberRole;
        this.memberStatus = memberStatus;
    }

    public static Member create(
            String email,
            String encodedPassword,
            String nickname
    ){
        return new Member(
                email,
                encodedPassword,
                nickname,
                MemberRole.USER,
                MemberStatus.PENDING
        );
    }

    public void activate(){
        this.memberStatus = MemberStatus.ACTIVE;
    }
}
