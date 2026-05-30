package com.winter.minor.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // 올바른 UI Model 임포트
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/article")
@RequiredArgsConstructor
@Slf4j
public class ArticleController { // 클래스명 오타 수정

    private final ArticleService articleService;

    // 1. 페이징 없는 목록 조회
    @GetMapping("/list-without-pagination")
    public String getArticleListWithoutPagination(Model model) {
        List<ArticleDto> articles = articleService.findAllWithoutPagination();
        model.addAttribute("articles", articles);
        return "article-list-without-pagination";
    }

    // 2. 페이징 및 정렬 목록 조회 (복합 정렬 조건 적용)
    @GetMapping("/list")
    public String getArticleList(
            @PageableDefault(page = 0, size = 10)
            @SortDefault.SortDefaults({
                    @SortDefault(sort = "id", direction = Sort.Direction.DESC),
                    @SortDefault(sort = "updated", direction = Sort.Direction.ASC)
            }) Pageable pageable, Model model) {
        
        Page<ArticleDto> page = articleService.findAll(pageable);
        model.addAttribute("page", page);
        return "article-list";
    }

    // 3. 게시글 상세 조회
    @GetMapping("/content")
    public String getArticle(@RequestParam("id") Long id, Model model) {
        model.addAttribute("article", articleService.findById(id));
        return "article-content";
    }

    // 4. 등록 폼 이동
    @GetMapping("/add")
    public String getArticleAdd(@ModelAttribute("article") ArticleForm articleForm) {
        articleForm.setDescription(""); // 초기화
        return "article-add";
    }

    // 5. 게시글 등록 처리
    @PostMapping("/add")
    public String postArticleAdd(@Valid @ModelAttribute("article") ArticleForm articleForm,
                                 BindingResult bindingResult,
                                 @AuthenticationPrincipal MemberUser memberUser) {
        
        // 비즈니스 밸리데이션 예시 (비속어 등)
        if (articleForm.getTitle() != null && articleForm.getTitle().contains("비속어")) {
            bindingResult.rejectValue("title", "SlangDetected", "비속어가 포함되어 있습니다.");
        }
        if (articleForm.getDescription() != null && articleForm.getDescription().contains("비속어")) {
            bindingResult.rejectValue("description", "SlangDetected", "비속어가 포함되어 있습니다.");
        }

        if (bindingResult.hasErrors()) {
            return "article-add";
        }

        articleService.create(memberUser.getId(), articleForm);
        return "redirect:/article/list";
    }

    // 6. 수정 폼 이동
    @GetMapping("/edit")
    public String getArticleEdit(@RequestParam("id") Long id, Model model) {
        ArticleDto articleDto = articleService.findById(id);
        ArticleForm articleForm = ArticleForm.builder()
                .id(articleDto.getId())
                .title(articleDto.getTitle())
                .description(articleDto.getDescription())
                .build();
                
        model.addAttribute("article", articleForm);
        return "article-edit";
    }

    // 7. 게시글 수정 처리
    @PostMapping("/edit")
    public String postArticleEdit(@Valid @ModelAttribute("article") ArticleForm articleForm,
                                  BindingResult bindingResult, 
                                  @AuthenticationPrincipal MemberUser memberUser) throws BadRequestException {
        
        if (bindingResult.hasErrors()) {
            return "article-edit";
        }
        
        articleService.update(memberUser.getId(), articleForm);
        return "redirect:/article/content?id=" + articleForm.getId();
    }

    // 8. 게시글 삭제 처리
    @GetMapping("/delete")
    public String getArticleDelete(@RequestParam("id") Long id) {
        articleService.delete(id);
        return "redirect:/article/list";
    }
}