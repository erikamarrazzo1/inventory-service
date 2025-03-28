package it.demo.interview.inventory.repository.customerorder;

import it.demo.interview.inventory.model.customerorder.CustomerOrderIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface CustomerOrderIndexRepository extends ElasticsearchRepository<CustomerOrderIndex, String> {
}
