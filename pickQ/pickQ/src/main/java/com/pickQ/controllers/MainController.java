package com.pickQ.controllers;

import com.pickQ.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MainController {

    // [추가] DB에 저장된 콘텐츠 목록 조회용 리포지토리 주입
    private final ContentRepository contentRepository;

    @GetMapping("/")
    public String home(Model model) {
        // [추가] 저장된 콘텐츠 목록을 메인 화면에 전달
        model.addAttribute("contents", contentRepository.findAll());
        return "main";
    }

    @GetMapping("/main")
    public String main(Model model) {
        // [추가] 저장된 콘텐츠 목록을 메인 화면에 전달
        model.addAttribute("contents", contentRepository.findAll());
        return "main";
    }
}