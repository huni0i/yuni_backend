package com.vtuberfansite.api.auth;

import com.vtuberfansite.service.auth.AuthService;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    private final AuthService authService;
//    private final OAuth2CallbackController oAuth2CallbackController;
//
//    public AuthController(AuthService authService, OAuth2CallbackController oAuth2CallbackController) {
//        this.authService = authService;
//        this.oAuth2CallbackController = oAuth2CallbackController;
//    }
//
//    @PostMapping("/signup")
//    public String signup(@RequestBody String body) {
//        return authService.signup(body);
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody String body) {
//        return authService.login(body);
//    }
//}


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody String body) {
        return authService.signup(body);
    }

    @PostMapping("/login")
    public String login(@RequestBody String body) {
        return authService.login(body);
    }
}
