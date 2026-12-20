
package com.codewalnut.searchhub.service;

import com.codewalnut.searchhub.dto.SearchResponse;
import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;
import com.codewalnut.searchhub.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductSearchServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductSearchService productSearchService;

    @Test
    void shouldSearchProductsSuccessfully() {

        Product product = new Product(
                "Alpha Drill",
                "alpha drill",
                ProductCategory.TOOLS,
                10000,
                true
        );

        Page<Product> productPage = new PageImpl<>(
                List.of(product),
                PageRequest.of(0, 20),
                1
        );

        when(productRepository.search(
                "alpha",
                ProductCategory.TOOLS,
                PageRequest.of(0, 20)
        )).thenReturn(productPage);

        SearchResponse response = productSearchService.search(
                "alpha",
                ProductCategory.TOOLS,
                0,
                20
        );

        assertEquals(1, response.items().size());
        assertEquals("Alpha Drill", response.items().get(0).name());
        assertEquals(ProductCategory.TOOLS,
                response.items().get(0).category());
        assertEquals(1, response.total());
        assertEquals(1, response.totalPages());

        verify(productRepository).search(
                "alpha",
                ProductCategory.TOOLS,
                PageRequest.of(0, 20)
        );
    }

    @Test
    void shouldNormalizeSearchQuery() {

        when(productRepository.search(
                "alpha",
                null,
                PageRequest.of(0, 20)
        )).thenReturn(Page.empty(PageRequest.of(0, 20)));

        productSearchService.search("  ALPHA  ", null, 0, 20);

        verify(productRepository).search(
                "alpha",
                null,
                PageRequest.of(0, 20)
        );
    }

    @Test
    void shouldReturnEmptyResultsWhenNoProductsFound() {

        Page<Product> emptyPage = new PageImpl<>(
                List.of(),
                PageRequest.of(0, 20),
                0
        );

        when(productRepository.search(
                "unknown",
                null,
                PageRequest.of(0, 20)
        )).thenReturn(emptyPage);

        SearchResponse response = productSearchService.search(
                "unknown",
                null,
                0,
                20
        );

        assertTrue(response.items().isEmpty());
        assertEquals(0, response.total());
        assertEquals(0, response.totalPages());
    }
}
