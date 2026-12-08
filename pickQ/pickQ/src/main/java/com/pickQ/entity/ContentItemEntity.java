package com.pickQ.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "content_items") // [추가] 콘텐츠에 속한 개별 문항/후보 저장용 테이블
@Getter
@Setter
@NoArgsConstructor
public class ContentItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 어떤 콘텐츠(ContentEntity)에 속한 문항인지 연결
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private ContentEntity content;

    private int itemOrder;      // 문항 순서 (1, 2, 3...)
    private String label;       // 문항 라벨 (예: 후보 A / 1번 문제)
    private String answer;      // 정답 / 후보명
    private String hint;        // 힌트
    private String mediaType;   // 미디어 방식 (이미지검색 / 클립보드 / 유튜브 등)
    private String mediaValue;  // 유튜브 링크/시작초 또는 이미지 정보

    public ContentItemEntity(ContentEntity content, int itemOrder, String label,
                             String answer, String hint, String mediaType, String mediaValue) {
        this.content = content;
        this.itemOrder = itemOrder;
        this.label = label;
        this.answer = answer;
        this.hint = hint;
        this.mediaType = mediaType;
        this.mediaValue = mediaValue;
    }
}