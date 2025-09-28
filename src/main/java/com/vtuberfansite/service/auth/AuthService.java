package com.vtuberfansite.service.auth;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public String signup(String body) {
        // TODO: DB 저장 로직
        return "회원가입 완료 (가짜)";
    }

    public String login(String body) {
        // TODO: JWT 발급 로직
        return "로그인 완료 (가짜)";
    }

    public String oauth2Login(String code, String state) {
        // TODO: Google/Naver OAuth 처리
        return "OAuth2 로그인 완료 (가짜)";
    }
}
