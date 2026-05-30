package com.winter.minor.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ArticleDto {
	private Long id;
	private Long memberId;
	private String name;
	private String email;
	private String title;
	private String description;
	private LocalDateTime created;
	private LocalDateTime updated;
}
	