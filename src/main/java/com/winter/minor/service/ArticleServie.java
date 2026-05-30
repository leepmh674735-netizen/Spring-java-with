package com.winter.minor.service;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.winter.minor.dto.ArticleDto;
import com.winter.minor.dto.ArticleForm;
import com.winter.minor.model.Article;
import com.winter.minor.model.Member;
import com.winter.minor.repository.ArticleRepository;
import com.winter.minor.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArticleService {

	private final MemberRepository memberRepository;
	private final ArticleRepository articleRepository;

	public Page<ArticleDto> findAll(Pageable pageable) {
		return articleRepository.findAll(pageable).map(this::mapToArticleDto);
	}

	public List<ArticleDto> findAllWithoutPagination() {
		return articleRepository.findAll().stream().map(this::mapToArticleDto).collect(Collectors.toList());
	}

	public ArticleDto findById(Long id) {
		return articleRepository.findById(id).map(this::mapToArticleDto).orElseThrow();
	}

	@Transactional
	public ArticleDto create(Long memberId, ArticleForm articleForm) {
		Member member = memberRepository.findById(memberId).orElseThrow();
		Article article = Article.builder().title(articleForm.getTitle()).description(articleForm.getDescription())
				.member(member).build();
		articleRepository.save(article);
		return mapToArticleDto(article);
	}

	@Transactional
	public ArticleDto update(Long memberId, ArticleForm articleForm) throws BadRequestException {
		Article article = articleRepository.findById(articleForm.getId()).orElseThrow();
		if (!article.getMember().getId().equals(memberId)) {
			throw new BadRequestException();
		}
		article.setTitle(articleForm.getTitle());
		article.setDescription(articleForm.getDescription());
		articleRepository.save(article);
		return mapToArticleDto(article);
	}

	@Transactional
	public void delete(Long id) {
		Article article = articleRepository.findById(id).orElseThrow();
		articleRepository.delete(article);
	}

	private ArticleDto mapToArticleDto(Article article) {
		return ArticleDto.builder().id(article.getId())
				.title(article.getTitle()).description(article.getDescription())
				.created(article.getCreated()).updated(article.getUpdated())
				.memberId(article.getMember().getId())
				.name(article.getMember().getName())
				 .email(article.getMember().getEmail()).build();
		
	}
}