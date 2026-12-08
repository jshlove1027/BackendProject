package com.pickQ.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "contents")
@Getter
@Setter
@NoArgsConstructor
public class ContentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;       // 콘텐츠 제목

    @Column(nullable = false)
    private String category;    // 카테고리 (음악, 인물, 영화/애니, 음식)

    @Column
    private String tags;        // 검색 태그 / 동의어

    @Column
    private String type;        // 호환성 유형 (기본 BOTH)

    @Column
    private String answer;      // 정답 / 후보명

    @Column
    private String hint;        // 힌트

    @Column
    private String authorEmail; // 작성자 이메일

    @Column
    private String createdAt;   // 생성일시

    public ContentEntity(String title, String category, String tags, String type, String answer, String hint, String authorEmail) {
        this.title = title;
        this.category = category;
        this.tags = tags;
        this.type = (type == null || type.isBlank()) ? "BOTH" : type;
        this.answer = answer;
        this.hint = hint;
        this.authorEmail = authorEmail;
        this.createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}