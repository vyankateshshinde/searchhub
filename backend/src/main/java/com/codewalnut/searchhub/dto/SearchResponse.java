package com.codewalnut.searchhub.dto;

import java.util.List;

public record SearchResponse(
        List<ProductResponse> items,
        int page,
        int size,
        long total,
        int totalPages
) {
}