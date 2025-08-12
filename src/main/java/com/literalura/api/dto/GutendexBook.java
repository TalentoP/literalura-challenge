package com.literalura.api.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GutendexBook(
        long id,
        String title,
        List<GutendexAuthor> authors,
        List<String> languages,
        @JsonAlias("download_count") Integer downloadCount) {}
