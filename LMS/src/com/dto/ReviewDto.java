package com.dto;

public record ReviewDto(
        int id,
        int rating,
        String review_text
) {
}
