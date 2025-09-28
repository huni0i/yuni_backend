package com.vtuberfansite.api.auth;

import com.vtuberfansite.service.auth.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth/oauth2")
public class OAuth2CallbackController {

    private final AuthService authService;

    public OAuth2CallbackController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/callback")
    public String oauth2Callback(@RequestParam String code, @RequestParam String state) {
        return authService.oauth2Login(code, state);
    }
}

