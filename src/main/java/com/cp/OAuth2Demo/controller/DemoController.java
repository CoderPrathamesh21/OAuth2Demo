package com.cp.OAuth2Demo.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public")
    public String publicAPI() {
        return "This is public api";
    }

    @GetMapping("/private")
    public String privateAPI(OAuth2AuthenticationToken token) {
        return "authenticated " + token.getPrincipal().getAttribute("email");
    }
}
