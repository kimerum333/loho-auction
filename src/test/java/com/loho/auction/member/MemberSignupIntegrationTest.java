package com.loho.auction.member;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.loho.auction.TestcontainersConfiguration;
import com.loho.auction.auth.domain.EmailVerificationToken;
import com.loho.auction.auth.infrastructure.JpaEmailVerificationTokenRepository;
import com.loho.auction.member.domain.Member;
import com.loho.auction.member.domain.MemberStatus;
import com.loho.auction.member.infrastructure.JpaMemberRepository;
import com.loho.auction.member.presentation.request.SignupRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
class MemberSignupIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private JpaMemberRepository memberRepository;
    @Autowired
    private JpaEmailVerificationTokenRepository emailVerificationTokenRepository;

    @BeforeEach
    void cleanUp(){
        emailVerificationTokenRepository.deleteAll();
        memberRepository.deleteAll();
    }


    @Test
    @DisplayName("회원가입에 성공하면 PENDING 상태의 회원과 이메일 인증 토큰이 저장된다.")
    void signupSuccess() throws Exception{
        //given
        SignupRequest request = new SignupRequest(
          "test@example.com",
        "password1234",
        "loho"
        );

        //when
        mockMvc.perform(
                post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isCreated());

        //then
        Member member = memberRepository.findByEmail("test@example.com").orElseThrow();

        assertThat(member.getEmail()).isEqualTo("test@example.com");
        assertThat(member.getNickname()).isEqualTo("loho");
        assertThat(member.getMemberStatus()).isEqualTo(MemberStatus.PENDING);

        EmailVerificationToken token = emailVerificationTokenRepository
                .findFirstByMemberOrderByCreatedAtDesc(member)
                .orElseThrow();

        assertThat(token.getToken()).isNotBlank();
        assertThat(token.getExpiresAt()).isNotNull();
        assertThat(token.isVerified()).isFalse();

    }

    @Test
    @DisplayName("이미 사용 중인 이메일로 회원가입하면 409 Conflict를 반환한다.")
    void signupFailsWhenEmailAlreadyExists() throws Exception{
        //given
        SignupRequest request = new SignupRequest(
                "test@example.com",
                "password1234",
                "loho"
        );
        mockMvc.perform(
                post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isCreated());

        //when
        mockMvc.perform(
                post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("MEMBER_001"));


        //then
        assertThat(memberRepository.count()).isEqualTo(1);
        assertThat(emailVerificationTokenRepository.count()).isEqualTo(1);


    }

    @Test
    @DisplayName("이미 사용중인 닉네임으로 회원가입하면 409 Conflict를 반환한다.")
    void signupFailsWhenDuplicatedNickname() throws Exception{
        //given
        SignupRequest request = new SignupRequest(
                "test@example.com",
                "password1234",
                "loho"
        );
        SignupRequest request2 = new SignupRequest(
                "different@example.com",
                "password12345",
                "loho"
        );
        mockMvc.perform(
                post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isCreated());

        //when
        mockMvc.perform(
                post("/api/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request2))
        ).andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("MEMBER_002"));

        //then
        assertThat(memberRepository.count()).isEqualTo(1);
        assertThat(emailVerificationTokenRepository.count()).isEqualTo(1);
    }
}
