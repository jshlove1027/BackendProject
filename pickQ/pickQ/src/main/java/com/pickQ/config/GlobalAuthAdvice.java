package com.pickQ.config;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalAuthAdvice {

    // 로그인된 상태인지(익명 사용자가 아닌지) 모든 Mustache 화면에 전달
    @ModelAttribute("isLoggedIn")
    public boolean isLoggedIn(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    // 로그아웃 폼(POST /logout)에도 CSRF 토큰이 필요하므로 전역으로 전달
    @ModelAttribute("csrfToken")
    public CsrfToken csrfToken(CsrfToken csrfToken) {
        return csrfToken;
    }
}