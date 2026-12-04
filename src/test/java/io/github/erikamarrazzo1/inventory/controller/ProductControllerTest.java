package io.github.erikamarrazzo1.inventory.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.erikamarrazzo1.inventory.controller.product.v1.ProductController;
import io.github.erikamarrazzo1.inventory.model.product.dto.ProductDto;
import io.github.erikamarrazzo1.inventory.service.ProductService;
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

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String BASE_PATH = "/api/v1/products";
    private static final String PRODUCT_CATEGORIES_PATH  = "/product-categories";
    private static final String ID_PATH  = "/" + 1L;

    @Test
    @Description("Test to create a product with success.")
    void testCreateProduct_Success() throws Exception {
        ProductDto mockProduct = new ProductDto();
        mockProduct.setId(1L);

        Mockito.when(productService.save(any())).thenReturn(mockProduct);

        mockMvc.perform(MockMvcRequestBuilders.post(BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mockProduct)))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to create a product with missing body request.")
    void testCreateProduct_MissingBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post(BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Description("Test to get a product with success.")
    void testGetProductById_Success() throws Exception {
        ProductDto mockProduct = new ProductDto();
        mockProduct.setId(1L);

        Mockito.when(productService.getById(anyLong())).thenReturn(Optional.of(mockProduct));

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH + ID_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to get a product with failure.")
    void testGetProductById_NotFound() throws Exception {
        Mockito.when(productService.getById(anyLong())).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH + ID_PATH))
                .andExpect(status().isNotFound());
    }

    @Test
    @Description("Test to get all product with success.")
    void testGetAllProducts_Success() throws Exception {
        ProductDto mockProduct = new ProductDto();
        List<ProductDto> productList = Collections.singletonList(mockProduct);

        Mockito.when(productService.getAll()).thenReturn(productList);

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to get all products by product category with success.")
    void testGetProductsByCategory_Success() throws Exception {
        ProductDto mockProduct = new ProductDto();
        List<ProductDto> productList = Collections.singletonList(mockProduct);

        Mockito.when(productService.getAllByCategoryId(anyLong())).thenReturn(productList);

        mockMvc.perform(MockMvcRequestBuilders.get(BASE_PATH + PRODUCT_CATEGORIES_PATH + ID_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to update a product with success.")
    void testUpdateProduct_Success() throws Exception {
        ProductDto mockProduct = new ProductDto();
        mockProduct.setId(1L);

        Mockito.when(productService.update(anyLong(), any())).thenReturn(mockProduct);

        mockMvc.perform(MockMvcRequestBuilders.patch(BASE_PATH + ID_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(mockProduct)))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test to update a product with missing body.")
    void testUpdateProduct_MissingBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.patch(BASE_PATH + ID_PATH)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Description("Test to delete a product with success.")
    void testDeleteProduct_Success() throws Exception {
        Mockito.doNothing().when(productService).deleteById(anyLong());

        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_PATH + ID_PATH))
                .andExpect(status().isNoContent());
    }

    @Test
    @Description("Test to delete a product with failure.")
    void testDeleteProduct_NotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(BASE_PATH + "/"))
                .andExpect(status().isNotFound());
    }
}

