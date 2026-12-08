package com.pickQ.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.format.DateTimeFormatter;
import lombok.Setter;

//회원가입일자를 받아오기 위한 라이브러리
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="member")
public class MemberEntity {
    @Id
    @GeneratedValue
    private Long mem_id;
    @Column
    private String mem_password;
    @Column
    private String mem_name;
    @Column
    private String mem_email;
    @Column
    private String mem_role;
    @Column
    private String mem_status;
    @Column
    private String mem_time;

    public MemberEntity(String mem_password, String mem_name, String mem_email,String mem_role,String mem_status,String mem_time) {
        this.mem_password=mem_password;
        this.mem_name=mem_name;
        this.mem_email=mem_email;
        this.mem_role="USER";
        this.mem_status="ACTIVE";
        //LocalDateTime값 string으로 변환
        this.mem_time=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


}
