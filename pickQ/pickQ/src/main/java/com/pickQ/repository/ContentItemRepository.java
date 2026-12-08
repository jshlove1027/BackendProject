package com.pickQ.repository;

import com.pickQ.entity.ContentItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentItemRepository extends JpaRepository<ContentItemEntity, Long> {

    // [추가] 특정 콘텐츠의 문항을 순서대로 조회
    List<ContentItemEntity> findByContentIdOrderByItemOrderAsc(Long contentId);
}