package com.winter.minor.mongodb;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.TextIndexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.TextScore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
importNoArgsConstructor;

@Document(collection = "article")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Article {

    @Id
    private String id;
    
    private String name;
    
    private String email;

    @TextIndexed(weight = 2)
    private String title;

    @TextIndexed
    private String description;

    @TextScore
    private Float score;
}