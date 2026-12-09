package com.pickQ.controllers;

import com.pickQ.entity.ContentEntity;
import com.pickQ.entity.ContentItemEntity;
import com.pickQ.repository.ContentItemRepository;
import com.pickQ.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PlayController {

    private final ContentRepository contentRepository;
    private final ContentItemRepository contentItemRepository;

    // 메인에서 콘텐츠 카드를 클릭했을 때 플레이 화면으로 이동
    @GetMapping("/play/{id}")
    public String playContent(@PathVariable("id") Long id, Model model) {
        ContentEntity content = contentRepository.findById(id).orElse(null);
        if (content == null) {
            return "redirect:/main";
        }

        // 해당 콘텐츠에 등록된 문항/후보 목록을 순서대로 조회
        List<ContentItemEntity> items = contentItemRepository.findByContentIdOrderByItemOrderAsc(id);

        model.addAttribute("content", content);
        model.addAttribute("items", items);
        return "play";
    }
}