
package com.codewalnut.searchhub.controller;

import com.codewalnut.searchhub.dto.ProductResponse;
import com.codewalnut.searchhub.dto.SearchResponse;
import com.codewalnut.searchhub.exception.GlobalExceptionHandler;
import com.codewalnut.searchhub.model.ProductCategory;
import com.codewalnut.searchhub.service.ProductSearchService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.MethodValidationPostProcessor;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProductSearchControllerTest {

    private MockMvc mockMvc;
    private ProductSearchService productSearchService;

    @BeforeEach
    void setUp() {

        productSearchService = mock(ProductSearchService.class);

        LocalValidatorFactoryBean validator =
                new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        MethodValidationPostProcessor processor =
                new MethodValidationPostProcessor();

        processor.setValidator(validator);
        processor.afterPropertiesSet();

        ProductSearchController controller =
                (ProductSearchController) processor.postProcessAfterInitialization(
                        new ProductSearchController(productSearchService),
                        "productSearchController"
                );

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setValidator(validator)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldReturnDefaultSearchResults() throws Exception {

        SearchResponse response = new SearchResponse(
                List.of(new ProductResponse(
                        "FIX-001",
                        "Alpha Drill",
                        ProductCategory.TOOLS,
                        10000
                )),
                0, 20, 1, 1
        );

        when(productSearchService.search("", null, 0, 20))
                .thenReturn(response);

        mockMvc.perform(get("/api/products/search"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].id").value("FIX-001"))
                .andExpect(jsonPath("$.items[0].name").value("Alpha Drill"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.totalPages").value(1));

        verify(productSearchService).search("", null, 0, 20);
    }

    @Test
    void shouldSearchByQueryAndCategory() throws Exception {

        when(productSearchService.search(
                "alpha", ProductCategory.TOOLS, 0, 10
        )).thenReturn(new SearchResponse(
                List.of(), 0, 10, 0, 0
        ));

        mockMvc.perform(get("/api/products/search")
                        .param("q", "alpha")
                        .param("category", "TOOLS")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isEmpty());

        verify(productSearchService).search(
                "alpha", ProductCategory.TOOLS, 0, 10
        );
    }

    @Test
    void shouldRejectInvalidCategory() throws Exception {

        mockMvc.perform(get("/api/products/search")
                        .param("category", "FOOD"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productSearchService);
    }

    @Test
    void shouldRejectQueryLongerThan80Characters() throws Exception {

        mockMvc.perform(get("/api/products/search")
                        .param("q", "a".repeat(81)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productSearchService);
    }

    @Test
    void shouldRejectInvalidPageAndSize() throws Exception {

        mockMvc.perform(get("/api/products/search")
                        .param("page", "-1"))
                .andExpect(status().isBadRequest());

        mockMvc.perform(get("/api/products/search")
                        .param("size", "101"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productSearchService);
    }
}
