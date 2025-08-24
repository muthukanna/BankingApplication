package com.customerservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.customerservice.models.Customer;

import com.customerservice.repository.CustomerRepository;

@Service
public class CustomerServiceImple implements CustomerService {

	// using setter injection
	private CustomerRepository repo;

	@Autowired
	public void setRepo(CustomerRepository repo) {
		this.repo = repo;
	}

	@Override
	@CachePut(value = "customer", key = "#Customer.cid")
	public String addCustomersorUpdate(Customer Customer) {
		if (repo.save(Customer).equals(Customer)) {
			return "Data inserted successfully";
		}
		return "Data not inserted";
	}

	@Override
	@CacheEvict(value = "customer", key = "#id")
	public String deleteCustomerById(Long id) {
		repo.deleteById(id);
		return "Deleted successfully";
	}

	@Override
	@Cacheable(value = "customer", key = "#id")
	public Customer findCustomerById(Long id) {
		Optional<Customer> customer = repo.findById(id);
		return customer.get();

	}

	@Override
	public List<Customer> findAllCustomer() {
		List<Customer> lst = repo.findAll();
		return lst;
	}

}