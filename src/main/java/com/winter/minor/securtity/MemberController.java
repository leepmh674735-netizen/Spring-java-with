package com.winter.minor.securtity;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.winter.minor.model.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class MemberController {

    private final ApiController apiController;
    
    private final List<Member> members = List.of(
        Member.builder().id(1L).name("윤서준").email("SeojunYoon@habit.co.kr").build(),
        Member.builder().id(2L).name("윤광철").email("KwangcheolYoo@hanbit.co.kr").build(),
        Member.builder().id(3L).name("공미영").email("MiyeongKon@hanbit.co.kr").build(),
        Member.builder().id(4L).name("김도윤").email("DoyunKim@hanbit.co.kr").build()
    );

    @GetMapping("/member/list")
    public String getMembers(Model model) {
        model.addAttribute("members", members);
        return "member-list";
    }
    
    @GetMapping("/member/list/1")
    public String getMembers1(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            log.info("{}", userDetails.getUsername());
            log.info("{}", userDetails.isEnabled());
            log.info("{}", userDetails.isAccountNonLocked());
            log.info("{}", userDetails.isAccountNonExpired());
            log.info("{}", userDetails.isCredentialsNonExpired());
        } else {
            log.info("userDetails is null");
        }
    	
        model.addAttribute("members", members);
        return "member-list";
    }
}