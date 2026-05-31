package com.winter.minor.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.winter.minor.model.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>{
   public int deleteByMember(Member member);
}
