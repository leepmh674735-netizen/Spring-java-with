package com.winter.minor.mongodb;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.Resource;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Order(0)
@Slf4j
public class DataInitializer implements ApplicationRunner {

    private final ObjectMapper objectMapper;
    private final MongoTemplate mongoTemplate;
    
    @Value("classpath:data/pharmacy.json")
    private Resource pharmacyJsonResource;
    
    @Value("classpath:data/article.json")
    private Resource articleJsonResource;
    
    private final PharmacyRepository pharmacyRepository;
    private final ArticleRepository articleRepository;
	
    @Override
    public void run(ApplicationArguments args) throws Exception {
        loadPharmacies();
        loadArticles();
    }
	
    public void loadPharmacies() throws IOException {
        if (pharmacyRepository.count() > 0) {
            log.info("MongoDB has {} pharmacies", pharmacyRepository.count());
            return;
        }
		
        try (InputStream is = pharmacyJsonResource.getInputStream()) {
            List<PharmacyJson> pharmacyJsons = objectMapper.readValue(
                is,
                new TypeReference<List<PharmacyJson>>() {}
            );
            
            var pharmacies = pharmacyJsons.stream().map(this::toEntity).toList();
            pharmacyRepository.saveAll(pharmacies);
            log.info("MongoDB initialized {} pharmacies", pharmacies.size());
        }
    }

    public void loadArticles() throws IOException {
        // article.json 데이터 로드 로직 구현 필요 시 작성
    }

    private Pharmacy toEntity(PharmacyJson json) {
        // PharmacyJson을 Pharmacy 엔티티로 변환하는 매핑 로직 구현 필요
        return Pharmacy.builder()
                .name(json.getName())
                .phone(json.getPhone())
                .address(json.getAddress())
                .location(json.getLocation())
                .build();
    }
}