package com.pickQ.controllers;

import com.pickQ.entity.MemberEntity;
import com.pickQ.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class SignupController {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    // 회원가입 화면 이동 + CSRF 토큰 전달
    @GetMapping("/signup")
    public String signupPage(@RequestParam(value = "error", required = false) String error,
                             CsrfToken csrfToken,
                             Model model) {
        if ("duplicate".equals(error)) {
            model.addAttribute("errorMsg", "이미 가입된 이메일입니다.");
        }
        if (csrfToken != null) {
            model.addAttribute("csrfToken", csrfToken);
        }
        return "signup";
    }

    // 회원가입 폼 제출 처리
    @PostMapping("/signup")
    public String signup(@RequestParam("email") String email,
                         @RequestParam("password") String password,
                         @RequestParam("name") String name) {
        // 1. 이메일 중복 검사
        if (memberRepository.findByEmail(email).isPresent()) {
            return "redirect:/signup?error=duplicate";
        }

        // 2. 비밀번호 암호화 후 회원 저장
        // MemberEntity 생성자에서 role/status/time 기본값을 세팅하므로 형식상 값 전달
        String encodedPassword = passwordEncoder.encode(password);
        MemberEntity member = new MemberEntity(
                encodedPassword,
                name,
                email,
                "USER",
                "ACTIVE",
                ""
        );
        memberRepository.save(member);

        // 3. 가입 완료 후 로그인 페이지로 이동
        return "redirect:/login";
    }
}