package it.demo.interview.inventory.service;

import it.demo.interview.inventory.model.product.Product;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.model.product.mapper.ProductMapper;
import it.demo.interview.inventory.repository.ProductRepository;
import it.demo.interview.inventory.util.UUIDUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @InjectMocks
    private ProductService productService;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    private Product product;
    private ProductDto productDto;

    private final static int PRODUCT_NUMBER_LENGTH = 8;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setProductNumber("12345678");

        productDto = new ProductDto();
        productDto.setId(1L);
        productDto.setProductNumber("12345678");
    }

    @Test
    void testSave() {
        when(productMapper.toEntity(productDto)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(productDto);

        ProductDto result = productService.save(productDto);

        Assertions.assertNotNull(result);
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void testUpdate() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productMapper.partialUpdate(productDto, product)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(productDto);

        ProductDto result = productService.update(1L, productDto);

        assertNotNull(result);
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void testGetById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productMapper.toDto(product)).thenReturn(productDto);

        Optional<ProductDto> result = productService.getById(1L);

        assertTrue(result.isPresent());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void testGetById_NotFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<ProductDto> result = productService.getById(1L);

        assertFalse(result.isPresent());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAll() {
        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productMapper.toDto(product)).thenReturn(productDto);

        List<ProductDto> allProducts = productService.getAll();

        assertNotNull(allProducts);
        assertEquals(1, allProducts.size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testDeleteById() {
        doNothing().when(productRepository).deleteById(1L);
        productService.deleteById(1L);
        verify(productRepository, times(1)).deleteById(1L);
    }
}
