package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderIndex;
import io.github.erikamarrazzo1.inventory.model.customerorder.dto.CustomerOrderDto;
import io.github.erikamarrazzo1.inventory.model.customerorder.mapper.CustomerOrderIndexMapper;
import io.github.erikamarrazzo1.inventory.model.customerorder.search.CustomerOrderSearchParams;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderIndexRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.elasticsearch.core.query.Query;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerOrderIndexServiceTest {

    @InjectMocks
    private CustomerOrderIndexService customerOrderIndexService;

    @Mock
    private CustomerOrderIndexRepository customerOrderIndexRepository;

    @Mock
    private CustomerOrderIndexMapper customerOrderIndexMapper;

    @Mock
    private ElasticsearchOperations elasticsearchOperations;

    private CustomerOrder customerOrder;
    private CustomerOrderSearchParams searchParams;
    private CustomerOrderIndex customerOrderIndex;

    @BeforeEach
    void setUp() {
        customerOrder = new CustomerOrder();
        customerOrder.setOrderNumber("ORD123");

        customerOrderIndex = new CustomerOrderIndex();
        customerOrderIndex.setOrderNumber("ORD123");

        searchParams = new CustomerOrderSearchParams();
        searchParams.setPage(0);
        searchParams.setSize(10);
    }

    @Test
    void testIndexOrder() {
        when(customerOrderIndexMapper.toOrderIndex(customerOrder)).thenReturn(customerOrderIndex);
        customerOrderIndexService.indexOrder(customerOrder);
        verify(customerOrderIndexRepository, times(1)).save(customerOrderIndex);
    }

    @Test
    void testSearchOrders() {
        List<SearchHit<CustomerOrderIndex>> searchHitsList = List.of(mock(SearchHit.class));
        SearchHits<CustomerOrderIndex> searchHits = mock(SearchHits.class);
        when(elasticsearchOperations.search((Query) any(), eq(CustomerOrderIndex.class))).thenReturn(searchHits);
        when(searchHits.getTotalHits()).thenReturn(1L);
        when(searchHits.stream()).thenReturn(searchHitsList.stream());
        when(customerOrderIndexMapper.toCustomerOrderDto(any())).thenReturn(new CustomerOrderDto());

        PageImpl<CustomerOrderDto> result = (PageImpl<CustomerOrderDto>) customerOrderIndexService.searchOrders(searchParams);

        verify(elasticsearchOperations, times(1)).search((Query) any(), eq(CustomerOrderIndex.class));
        assert result.getContent().size() == 1;
    }

    @Test
    void testDeleteFromIndex() {
        doNothing().when(customerOrderIndexRepository).deleteById("ORD123");
        customerOrderIndexService.deleteFromIndex("ORD123");
        verify(customerOrderIndexRepository, times(1)).deleteById("ORD123");
    }

}

