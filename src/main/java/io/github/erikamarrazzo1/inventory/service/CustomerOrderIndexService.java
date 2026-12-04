package io.github.erikamarrazzo1.inventory.service;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrder;
import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderIndex;
import io.github.erikamarrazzo1.inventory.model.customerorder.dto.CustomerOrderDto;
import io.github.erikamarrazzo1.inventory.model.customerorder.mapper.CustomerOrderIndexMapper;
import io.github.erikamarrazzo1.inventory.model.customerorder.search.CustomerOrderSearchParams;
import io.github.erikamarrazzo1.inventory.repository.CustomerOrderIndexRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CustomerOrderIndexService {

    private final CustomerOrderIndexRepository customerOrderIndexRepository;
    private final CustomerOrderIndexMapper customerOrderIndexMapper;
    private final ElasticsearchOperations elasticsearchOperations;

    public CustomerOrderIndexService(CustomerOrderIndexRepository customerOrderIndexRepository,
                                     CustomerOrderIndexMapper customerOrderIndexMapper,
                                     ElasticsearchOperations elasticsearchOperations) {
        this.customerOrderIndexRepository = customerOrderIndexRepository;
        this.customerOrderIndexMapper = customerOrderIndexMapper;
        this.elasticsearchOperations = elasticsearchOperations;
    }

    public void indexOrder(CustomerOrder customerOrder) {
        log.info("Creating index of order with number {}...", customerOrder.getOrderNumber());
        CustomerOrderIndex customerOrderIndex = customerOrderIndexMapper.toOrderIndex(customerOrder);
        customerOrderIndexRepository.save(customerOrderIndex);
        log.info("Order with number {} indexed successfully.", customerOrder.getOrderNumber());
    }

    public Page<CustomerOrderDto> searchOrders(CustomerOrderSearchParams params) {
        log.info("Searching orders with parameters {}", params.toString());

        PageRequest pageRequest = PageRequest.of(params.getPage(), params.getSize());

        Criteria criteria = new Criteria();
        addOrderNumberFilter(criteria, params);
        addStartDateFilter(criteria, params);
        addStartEndFilter(criteria, params);
        addStatusFilter(criteria, params);

        CriteriaQuery query = new CriteriaQuery(criteria);
        query.setPageable(pageRequest);

        SearchHits<CustomerOrderIndex> searchHits = elasticsearchOperations.search(query, CustomerOrderIndex.class);

        return new PageImpl<>(
                searchHits.stream()
                        .map(SearchHit::getContent)
                        .map(customerOrderIndexMapper::toCustomerOrderDto)
                        .collect(Collectors.toList()), pageRequest, searchHits.getTotalHits()
        );
    }

    public void deleteFromIndex(String orderNumber) {
        log.debug("Deleting index of order with number {}...", orderNumber);
        customerOrderIndexRepository.deleteById(orderNumber);
        log.debug("Order with number {} deleted successfully from index.", orderNumber);
    }

    private void addOrderNumberFilter(Criteria criteria, CustomerOrderSearchParams params) {
        if (params.getOrderNumber() != null && !params.getOrderNumber().isEmpty()) {
            log.info("Adding filter numberOrder {}...", params.getOrderNumber());
            criteria.and(new Criteria("orderNumber").contains(params.getOrderNumber()));
        }
    }

    private void addStartDateFilter(Criteria criteria, CustomerOrderSearchParams params) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (params.getStartDate() != null) {
            log.info("Adding filter startDate {}...", params.getStartDate());
            criteria.and(new Criteria("createDate").greaterThanEqual(params.getStartDate().format(formatter)));
        }
    }

    private void addStatusFilter(Criteria criteria, CustomerOrderSearchParams params) {
        if (params.getStatus() != null && !params.getStatus().isEmpty()) {
            log.info("Adding filter status {}...", params.getStatus());
            criteria.and(new Criteria("status").contains(params.getStatus()));
        }
    }

    private void addStartEndFilter(Criteria criteria, CustomerOrderSearchParams params) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (params.getEndDate() != null) {
            log.info("Adding filter endDate {}...", params.getEndDate());
            criteria.and(new Criteria("createDate").lessThanEqual(params.getEndDate().format(formatter)));
        }
    }

}
