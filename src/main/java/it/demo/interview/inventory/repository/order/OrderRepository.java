package it.demo.interview.inventory.repository.order;

import it.demo.interview.inventory.model.customerorder.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {

}
