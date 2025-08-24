package com.customerservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customerservice.models.Customer;
import com.customerservice.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	private CustomerService customerService;

	CustomerController(CustomerService customerService) {
		this.customerService = customerService;

	}
	
	@GetMapping(value = "/findcustomer/all")
	public List<Customer> findAllCustomer() {
		return customerService.findAllCustomer();
	}

	@PostMapping("/addcustomer")
	public String addCustomersorUpdate(@RequestBody Customer Customer) {
		return customerService.addCustomersorUpdate(Customer);
	}

	@GetMapping("/findcustomer/{id}")
	public Customer findCustomerById(@RequestBody Customer customer, @PathVariable Long id) {
		return customerService.findCustomerById(id);
	}

	

	@DeleteMapping("/delete/{id}")
	public String deleteCustomerById(@PathVariable Long id) {
		return customerService.deleteCustomerById(id);
	}

}
