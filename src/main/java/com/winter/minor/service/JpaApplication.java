package com.winter.minor.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.winter.minor.model.Article;
import com.winter.minor.model.Member;
import com.winter.minor.repository.ArticleRepository;
import com.winter.minor.repository.MemberRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
@Order(2)
public class JpaApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;
    private final ArticleRepository articleRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        var test = memberRepository.findById(1L);
        var member = memberRepository.findMember("윤서준").getFirst();
        
        var article = Article.builder()
                .title("방학 첫날이다")
                .description("오늘은 열심히 방학 숙제를 했다")
                .member(member).build();
        articleRepository.save(article);
        
        var articles = articleRepository.findAll();
        log.info("{}", articles);
        
        Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "id"));
        var page = articleRepository.findAll(pageable);
        log.info("numberOfElements: {}", page.getNumberOfElements());  
        log.info("totalPages {}", page.getTotalPages());
        log.info("hasNext {}", page.hasNext());
        log.info("hasPrevious {}", page.hasPrevious());
        
        var contentArticles = page.getContent();
        log.info("{}", contentArticles);
        contentArticles.forEach(a -> log.info("{}", a));
        
        Example<Member> probe = Example.of(
                Member.builder().name("윤").age(10).build(),
                ExampleMatcher.matching()
                              .withIgnoreCase()
                              .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING)
        );
        
        var members = memberRepository.findAll(probe);
        log.info("{}", members);
        
        var m1 = memberRepository.findMember("윤서준").getFirst();
        var m2 = memberRepository.findById(1L).get();
        
        if (m1 == m2) {
            log.info(">> 동일 객체 :{} {}", m1, m2);
        } else {
            log.info(">> 다른 객체 : {} {}", m1, m2);
        }
        
        m1.setAge(99);
    }
}