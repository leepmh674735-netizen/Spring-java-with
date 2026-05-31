package com.winter.burst;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.winter.minor.model.Article;
import com.winter.minor.model.Member;
import com.winter.minor.model.Product;
import com.winter.minor.repository.ArticleRepository;
import com.winter.minor.repository.MemberRepository;
import com.winter.minor.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@Order(1)
public class DataInitializer implements ApplicationRunner {

    private final MemberRepository memberRepository;
    private final ArticleRepository articleRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if (memberRepository.count() == 0) {
            var members = List.of(
                    Member.builder().name("윤서준").email("SeojoonYoon@hanbit.co.kr").age(10).build(),
                    Member.builder().name("윤광철").email("KwangcheolYoon@hanbit.co.kr").age(43).build(),
                    Member.builder().name("공미영").email("MiyeongKong@hanbit.co.kr").age(23).build(),
                    Member.builder().name("김도윤").email("DoyunKim@hanbit.co.kr").age(10).build()
            );
            memberRepository.saveAll(members);
        }
        
        if (articleRepository.count() == 0) {
            var member = memberRepository.findByName("윤서준").get(0);
            for (int i = 0; i < 100; i++) {
                var article = Article.builder()
                        .title("제목 " + i)
                        .description("본문 " + i)
                        .member(member)
                        .build();
                articleRepository.save(article);
            }
        }

        if (productRepository.count() == 0) {
            var products = List.of(
                    Product.builder().name("맥북").price(120000).build(),
                    Product.builder().name("아이폰").price(150000).build()
            );
            productRepository.saveAll(products);
        }
    }
}