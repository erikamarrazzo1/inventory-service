package io.github.erikamarrazzo1.inventory.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.erikamarrazzo1.inventory.controller.productcategory.v1.ProductCategoryController;
import io.github.erikamarrazzo1.inventory.model.productcategory.dto.ProductCategoryDto;
import io.github.erikamarrazzo1.inventory.service.ProductCategoryService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Description;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductCategoryController.class)
class ProductCategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductCategoryService productCategoryService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String BASE_PATH = "/api/v1/product-categories";
    private static final String ID_PATH = "/" + 1L;

    @Test
    @Description("Test to create a product category with success.")
    void testCreateProductCategory_Success() throws Exception {
        ProductCategoryDto mockCategory = new ProductCategoryDto();
        mockCategory.setId(1L);

        Mockito.when(productCategoryService.save(any())).thenReturn(mockCategory);

        mockMvc.perform(MockMvcRequestBuilders.post(BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mockCategory)))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to create a product category with missing body request.")
    void testCreateProductCategory_MissingBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post(BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Description("Test to get a product with success.")
    void testGetProductCategoryById_Success() throws Exception {
        ProductCategoryDto mockCategory = new ProductCategoryDto();
        mockCategory.setId(1L);

        Mockito.when(productCategoryService.getById(anyLong())).thenReturn(Optional.of(mockCategory));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH + ID_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to get a product with failure.")
    void testGetProductCategoryById_NotFound() throws Exception {
        Mockito.when(productCategoryService.getById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH + ID_PATH))
                .andExpect(status().isNotFound());
    }

    @Test
    @Description("Test to get all product category with success.")
    void testGetAllProductCategories_Success() throws Exception {
        ProductCategoryDto mockCategory = new ProductCategoryDto();
        List<ProductCategoryDto> categoryList = Collections.singletonList(mockCategory);

        Mockito.when(productCategoryService.getAll()).thenReturn(categoryList);

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to delete a product category with success.")
    void testDeleteProductCategory_Success() throws Exception {
        Mockito.doNothing().when(productCategoryService).deleteById(anyLong());

        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_PATH + ID_PATH))
                .andExpect(status().isNoContent());
    }

    @Test
    @Description("Test to delete a product category with failure.")
    void testDeleteProductCategory_NotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_PATH + "/"))
                .andExpect(status().isNotFound());
    }
}

