package io.github.erikamarrazzo1.inventory;

import io.github.erikamarrazzo1.inventory.repository.CustomerOrderIndexRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
class InventoryApplicationTests {

	@MockitoBean
	private CustomerOrderIndexRepository customerOrderIndexRepository;

	@Test
	void contextLoads() {}

}
