package it.demo.interview.inventory.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import it.demo.interview.inventory.controller.customerorder.v1.CustomerOrderController;
import it.demo.interview.inventory.model.customerorder.dto.CustomerOrderDto;
import it.demo.interview.inventory.model.product.dto.ProductDto;
import it.demo.interview.inventory.service.CustomerOrderIndexService;
import it.demo.interview.inventory.service.CustomerOrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Description;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerOrderController.class)
class CustomerOrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CustomerOrderService customerOrderService;

    @MockitoBean
    private CustomerOrderIndexService customerOrderIndexService;

    private final static String CUSTOMER_ORDERS_BASE_PATH = "/api/v1/customer-orders";
    private static final String ID_PATH  = "/" + 123L;

    @Test
    @Description("Test API to create a customer order from a list of products.")
    void testCreateCustomerOrder() throws Exception {
        CustomerOrderDto mockOrder = new CustomerOrderDto();
        List<CustomerOrderDto.ProductDto> products = new ArrayList<>();
        Mockito.when(customerOrderService.saveAndIndex(any())).thenReturn(mockOrder);

        mockMvc.perform(MockMvcRequestBuilders.post(CUSTOMER_ORDERS_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsBytes(products)))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test API to get an existent customer order.")
    void testGetCustomerOrder_Success() throws Exception {
        CustomerOrderDto mockOrder = new CustomerOrderDto();
        mockOrder.setOrderNumber("123");
        Mockito.when(customerOrderService.getByOrderNumber(anyString())).thenReturn(Optional.of(mockOrder));

        mockMvc.perform(MockMvcRequestBuilders.get(CUSTOMER_ORDERS_BASE_PATH + ID_PATH))
                .andExpect(status().isOk());
    }

    @Test
    @Description("Test API to get a not existent customer order.")
    void testGetCustomerOrder_NotFound() throws Exception {
        Mockito.when(customerOrderService.getByOrderNumber(anyString())).thenReturn(Optional.empty());

        mockMvc.perform(MockMvcRequestBuilders.get(CUSTOMER_ORDERS_BASE_PATH + ID_PATH))
                .andExpect(status().isNotFound());
    }

    @Test
    @Description("Test API to delete an existent customer order.")
    void testDeleteCustomerOrder_Success() throws Exception {
        Mockito.doNothing().when(customerOrderService).deleteByOrderNumber(anyString());

        mockMvc.perform(MockMvcRequestBuilders.delete(CUSTOMER_ORDERS_BASE_PATH + ID_PATH))
                .andExpect(status().isNoContent());
    }

    @Test
    @Description("Test API to delete with missing param.")
    void testDeleteCustomerOrder_NotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(CUSTOMER_ORDERS_BASE_PATH + "/"))
                .andExpect(status().isNotFound());
    }

}
