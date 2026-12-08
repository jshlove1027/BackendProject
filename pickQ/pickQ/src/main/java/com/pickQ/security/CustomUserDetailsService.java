package com.pickQ.security;

import com.pickQ.entity.MemberEntity;
import com.pickQ.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final MemberRepository memberRepository;

    // 로그인 시 사용자가 입력한 아이디(여기서는 이메일)를 받아서 DB에서 회원을 찾음
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. 이메일로 회원 조회 (없으면 UsernameNotFoundException -> 로그인 실패 처리)
        MemberEntity member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("해당 이메일의 회원을 찾을 수 없습니다: " + email));

        // 2. 계정 상태 확인 (ACTIVE가 아니면 비활성화 처리)
        // 친구가 정지/탈퇴 상태 값을 다르게 쓰면 여기 조건을 맞추면 됨
        boolean isDisabled = member.getMem_status() != null
                && !member.getMem_status().equalsIgnoreCase("ACTIVE");

        // 3. 권한 확인 (USER -> ROLE_USER, ADMIN -> ROLE_ADMIN으로 처리됨)
        String role = (member.getMem_role() == null || member.getMem_role().isBlank())
                ? "USER"
                : member.getMem_role().replace("ROLE_", "");

        // 4. Spring Security가 인증에 사용할 UserDetails 객체 반환
        return User.builder()
                .username(member.getMem_email())
                .password(member.getMem_password())
                .roles(role)
                .disabled(isDisabled)
                .build();
    }
}