package it.demo.interview.inventory.repository.order;

import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface OrderIndexRepository extends ElasticsearchRepository<CustomerOrderIndex, String> {
}
