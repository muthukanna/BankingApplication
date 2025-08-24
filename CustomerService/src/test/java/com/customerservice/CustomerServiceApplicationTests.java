package com.customerservice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.customerservice.models.Customer;
import com.customerservice.repository.CustomerRepository;
import com.customerservice.service.CustomerServiceImple;

@SpringBootTest
class CustomerServiceApplicationTests {

	@Autowired
	CustomerServiceImple customerService;

	@Mock
	CustomerRepository customerRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testFindCustomerByIdCaching() {
		Long id = 1L;
		Customer customer = new Customer();
		customer.setCid(id);
		customer.setCname("Test Name");
		when(customerRepository.findById(id)).thenReturn(Optional.of(customer));

		Customer firstCall = customerService.findCustomerById(id);
		Customer secondCall = customerService.findCustomerById(id);

		assertThat(firstCall).isEqualTo(secondCall);
		verify(customerRepository, times(1)).findById(id);
	}
}