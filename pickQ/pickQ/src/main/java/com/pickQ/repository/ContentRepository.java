package com.pickQ.repository;

import com.pickQ.entity.ContentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentRepository extends JpaRepository<ContentEntity, Long> {

    // 유형별 콘텐츠 조회 (예: QUIZ, WORLDCUP 등)
    List<ContentEntity> findByType(String type);
}