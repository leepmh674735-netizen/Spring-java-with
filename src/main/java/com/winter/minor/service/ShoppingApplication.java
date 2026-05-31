package com.winter.minor.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.winter.minor.model.ProductOrder;
import com.winter.minor.repository.MemberRepository;
import com.winter.minor.repository.ProductOrderRepository;
import com.winter.minor.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class ShoppingApplication implements ApplicationRunner {
    private final ProductRepository productRepository;
    private final ProductOrderRepository productOrderRepository;
    private final MemberRepository memberRepository;
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        var member = memberRepository.findById(1L).orElseThrow();
        var product = productRepository.findById(1L).orElseThrow();
        
        var order = ProductOrder.builder().member(member).product(product).build();
        productOrderRepository.save(order);
        log.info("{}", order);
        
        var orders = productOrderRepository.findAll();
        log.info("{}", orders);
        
        var memberOrders = productOrderRepository.findByMember(member);
        log.info("{}", memberOrders);
    }
}