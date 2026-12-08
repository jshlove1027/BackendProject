package com.pickQ.controllers;

import com.pickQ.entity.ContentEntity;
import com.pickQ.entity.ContentItemEntity;
import com.pickQ.repository.ContentItemRepository;
import com.pickQ.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ContentController {

    private final ContentRepository contentRepository;
    // [추가] 개별 문항 저장용 리포지토리
    private final ContentItemRepository contentItemRepository;

    @GetMapping("/articles/createContents")
    public String createForm() {
        return "articles/createContents";
    }

    @PostMapping("/articles/createContents")
    public String createContent(@RequestParam("title") String title,
                                @RequestParam("category") String category,
                                @RequestParam(value = "tags", required = false) String tags,
                                @RequestParam(value = "type", defaultValue = "BOTH") String type,
                                @RequestParam(value = "answer", required = false) String answer,
                                @RequestParam(value = "hint", required = false) String hint,
                                // [추가] 수업 방식대로 name="answers", name="hints" 입력칸 여러 개를 List로 바로 받음
                                @RequestParam(value = "answers", required = false) List<String> answers,
                                @RequestParam(value = "hints", required = false) List<String> hints,
                                Authentication authentication) {
        String authorEmail = (authentication != null) ? authentication.getName() : "anonymous";

        ContentEntity content = new ContentEntity(title, category, tags, type, answer, hint, authorEmail);
        ContentEntity savedContent = contentRepository.save(content);

        int savedItemCount = 0;

        // [추가] '+ 문항 추가하기'로 추가된 문항 목록 저장
        if (answers != null) {
            for (int i = 0; i < answers.size(); i++) {
                String itemAnswer = answers.get(i) != null ? answers.get(i).trim() : "";
                String itemHint = (hints != null && i < hints.size() && hints.get(i) != null)
                        ? hints.get(i).trim() : "";

                if (itemAnswer.isBlank() && itemHint.isBlank()) {
                    continue;
                }

                ContentItemEntity itemEntity = new ContentItemEntity(
                        savedContent,
                        savedItemCount + 1,
                        "문항 " + (savedItemCount + 1),
                        itemAnswer,
                        itemHint,
                        "",
                        ""
                );
                contentItemRepository.save(itemEntity);
                savedItemCount++;
            }
        }

        // [추가] 추가 버튼을 안 누르고 기본 입력칸에만 적은 경우 1개 저장
        if (savedItemCount == 0 && ((answer != null && !answer.isBlank()) || (hint != null && !hint.isBlank()))) {
            ContentItemEntity singleItem = new ContentItemEntity(
                    savedContent,
                    1,
                    "문항 1",
                    answer.trim(),
                    hint != null ? hint.trim() : "",
                    "",
                    ""
            );
            contentItemRepository.save(singleItem);
            savedItemCount = 1;
        }

        System.out.println("[콘텐츠 저장 완료] id=" + savedContent.getId()
                + ", title=" + savedContent.getTitle()
                + ", items=" + savedItemCount);

        return "redirect:/main";
    }
}