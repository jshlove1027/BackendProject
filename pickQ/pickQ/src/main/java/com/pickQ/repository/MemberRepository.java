package com.pickQ.repository;

import com.pickQ.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// JpaRepository<엔티티 타입, PK 타입>
// MemberEntity의 기본키(@Id)가 Long 타입인 mem_id이므로 <MemberEntity, Long> 지정
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {

    // [수정 포인트 1]
    // MemberEntity의 이메일 필드명이 mem_email로 언더바(_)가 들어가 있어서
    // 메서드 이름 규칙(findByMem_email) 대신 JPQL(@Query)로 명시적으로 조회함[cite: 10]
    // 만약 친구가 엔티티 필드명을 email이나 memEmail로 바꾼다면 이 쿼리의 m.mem_email도 같이 수정해야 함
    @Query("SELECT m FROM MemberEntity m WHERE m.mem_email = :email")
    Optional<MemberEntity> findByEmail(@Param("email") String email);
}