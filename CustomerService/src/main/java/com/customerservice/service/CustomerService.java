package com.customerservice.service;

import java.util.List;

import com.customerservice.models.Customer;

public interface CustomerService {

	public String addCustomersorUpdate(Customer Customer);

	public Customer findCustomerById(Long id);

	public List<Customer> findAllCustomer();

	public String deleteCustomerById(Long id);

}
