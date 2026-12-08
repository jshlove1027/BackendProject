package com.pickQ.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // 설정 클래스임을 알림
@EnableWebSecurity // Spring Security 웹 보안 활성화
public class SecurityConfig {

    // [14주차 핵심 빈 - 비밀번호 암호화]
    // 회원가입 시 비밀번호를 암호화해서 저장할 때와, 로그인 시 입력 비번과 DB 비번을 비교할 때 사용
    // 주의: 기존에 평문("1234")으로 DB에 넣어둔 회원이 있으면 BCrypt 검증에서 실패하므로 회원가입/초기데이터도 encoder.encode()로 넣어야 함
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // [14주차 핵심 - 보안 필터 체인 설정]
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. URL별 접근 권한(인가: Authorization) 설정
                // [수정 포인트 4] 친구가 만든 페이지/API 경로가 생기면 여기 requestMatchers에 추가해야 함
                .authorizeHttpRequests(auth -> auth
                        // 누구나(비로그인 포함) 접근 가능한 경로: 메인, 소개, 검색, 로그인, 회원가입, 정적 리소스(css/images), H2 콘솔
                        .requestMatchers("/", "/main", "/intro", "/search", "/login", "/signup", "/css/**", "/images/**", "/h2-console/**").permitAll()
                        // "/admin/**" 경로는 mem_role이 ADMIN(ROLE_ADMIN)인 사용자만 접근 가능
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // 그 외 나머지 모든 요청은 로그인한 사용자만 접근 가능
                        .anyRequest().authenticated()
                )

                // 2. 폼 로그인 설정
                // [수정 포인트 5] 로그인 HTML/Mustache 폼의 input name 속성과 아래 usernameParameter / passwordParameter를 맞춰야 함
                .formLogin(form -> form
                        .loginPage("/login") // 커스텀 로그인 페이지 GET URL (없으면 Security 기본 로그인 화면이 뜸)
                        .loginProcessingUrl("/login") // 로그인 폼 action POST URL (컨트롤러 안 만들어도 Security가 가로채서 인증 처리)
                        .usernameParameter("email") // 로그인 폼에서 이메일 입력창의 name="email"과 매칭
                        .passwordParameter("password") // 로그인 폼에서 비밀번호 입력창의 name="password"와 매칭
                        .defaultSuccessUrl("/", true) // 로그인 성공 시 이동할 기본 페이지 (true면 항상 "/"로 이동)
                        .failureUrl("/login?error") // 로그인 실패 시 이동할 URL (쿼리 파라미터 error로 실패 안내 가능)
                        .permitAll()
                )

                // 3. 로그아웃 설정
                .logout(logout -> logout
                        .logoutUrl("/logout") // 로그아웃 요청 URL
                        .logoutSuccessUrl("/") // 로그아웃 성공 후 이동할 페이지
                );

        // [H2 콘솔용 설정]
        // H2 DB 콘솔은 브라우저 frame/iframe을 쓰는데, Security 기본 설정이 이를 막으므로 sameOrigin으로 허용
        // (운영 단계나 보안 강화 시에는 필요에 따라 조정)
        http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }
}