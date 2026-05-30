package com.winter.minor.repository;

import java.lang.reflect.Member;

import org.springframework.data.jpa.repository.JpaRepository;

import com.winter.minor.model.Article;

import jakarta.transaction.Transactional;

public interface ArtideRepository extends JpaRepository<Article, Long> {
    @Transactional
    void deleteAllByMember(Member member);
}