package com.loho.auction.member.presentation;

import com.loho.auction.member.application.MemberService;
import com.loho.auction.member.presentation.request.SignupRequest;
import com.loho.auction.member.presentation.response.SignupResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(
            MemberService memberService
    ){
        this.memberService = memberService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SignupResponse signUp(@RequestBody SignupRequest signupRequest){
        memberService.signUp(
                signupRequest.email(),
                signupRequest.password(),
                signupRequest.nickname()
        );
        return new SignupResponse(
                "임시 회원가입이 완료되었습니다. 발송된 이메일을 통해 회원가입 절차를 마무리해주세요."
        );
    }
}
