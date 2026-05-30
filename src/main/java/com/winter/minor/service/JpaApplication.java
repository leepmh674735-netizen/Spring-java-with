package com.winter.minor.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
@Order(2)
public class JpaApplication implements ApplicationRunner {
	private final MemverRepository memberRepository;
	private final AricleRepository articleRepository;
	
	@Override
	public void run(ApplicationArguments args)throws Exception{
		var test = memberRepository.findById(1L);
		
		
		
		
		
	}
	

}
