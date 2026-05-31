package com.winter.minor.securtity;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.winter.minor.model.Member;
import com.winter.minor.service.Product;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = {"http://hanbit.co.kr", "http://campus.co.kr"})
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final List<Product> products = List.of(
        new Product(1L, "애플와치", "애플에서 출시한 스마트와치"),
        new Product(2L, "갤럭시와치", "삼성에서 출시한 스마트와치"),
        new Product(3L, "미밴드", "샤오미에서 출시한 스마트 밴드")
    );
	
    private final List<Member> members = List.of(
        Member.builder().id(1L).name("윤서준").email("SeojunYoo@hanbit.co.kr").build(),
        Member.builder().id(2L).name("윤광철").email("KwangcheolYoon@hanbit.co.kr").build(),
        Member.builder().id(3L).name("공미영").email("MiyeongKon@hanbit.co.kr").build(),
        Member.builder().id(4L).name("김도윤").email("DoyunKim@habit.co.kr").build()
    );
      
    @GetMapping("/products")
    public List<Product> getProducts() {
        return products;
    }
    
    @GetMapping("/members")
    public List<Member> getMembers() {
        return members;
    }
}