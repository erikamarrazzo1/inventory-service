package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.productcategory.ProductCategory;
import io.github.erikamarrazzo1.inventory.model.productcategory.dto.ProductCategoryDto;
import io.github.erikamarrazzo1.inventory.model.productcategory.mapper.ProductCategoryMapper;
import io.github.erikamarrazzo1.inventory.repository.ProductCategoryRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductCategoryServiceTest {

    @InjectMocks
    private ProductCategoryService productCategoryService;

    @Mock
    private ProductCategoryRepository productCategoryRepository;

    @Mock
    private ProductCategoryMapper productCategoryMapper;

    private ProductCategoryDto productCategoryDto;
    private ProductCategory productCategory;

    @BeforeEach
    void setUp() {
        productCategoryDto = new ProductCategoryDto();
        productCategoryDto.setId(1L);

        productCategory = new ProductCategory();
        productCategory.setId(1L);
    }

    @Test
    void testSave() {
        when(productCategoryMapper.toEntity(productCategoryDto)).thenReturn(productCategory);
        when(productCategoryRepository.save(productCategory)).thenReturn(productCategory);
        when(productCategoryMapper.toDto(productCategory)).thenReturn(productCategoryDto);
        ProductCategoryDto result = productCategoryService.save(productCategoryDto);
        assertNotNull(result);
        verify(productCategoryRepository, times(1)).save(productCategory);
    }

    @Test
    void testGetById_Found() {
        when(productCategoryRepository.findById(1L)).thenReturn(Optional.of(productCategory));
        when(productCategoryMapper.toDto(productCategory)).thenReturn(productCategoryDto);
        Optional<ProductCategoryDto> result = productCategoryService.getById(1L);
        assertTrue(result.isPresent());
        verify(productCategoryRepository, times(1)).findById(1L);
    }

    @Test
    void testGetById_NotFound() {
        when(productCategoryRepository.findById(1L)).thenReturn(Optional.empty());
        Optional<ProductCategoryDto> result = productCategoryService.getById(1L);
        Assertions.assertFalse(result.isPresent());
        verify(productCategoryRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAll() {
        List<ProductCategory> categories = Arrays.asList(productCategory);
        when(productCategoryRepository.findAll()).thenReturn(categories);
        when(productCategoryMapper.toDto(productCategory)).thenReturn(productCategoryDto);
        List<ProductCategoryDto> result = productCategoryService.getAll();
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(productCategoryRepository, times(1)).findAll();
    }

    @Test
    void testDeleteById() {
        productCategoryService.deleteById(1L);
        verify(productCategoryRepository, times(1)).deleteById(1L);
    }
}
