package io.github.erikamarrazzo1.inventory.repository;

import io.github.erikamarrazzo1.inventory.model.customerorder.CustomerOrderIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface CustomerOrderIndexRepository extends ElasticsearchRepository<CustomerOrderIndex, String> {
}
