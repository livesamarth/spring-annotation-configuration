package com.jfs.service;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jfs.model.Customer;
import com.jfs.repository.CustomerRepository;
@Service("customerService")
public class CustomerServiceImpl implements CustomerService {
	@Autowired
	private CustomerRepository customerRepository;
//	@Autowired //SETTER INJECTION
//	public void setCustomerRepository(CustomerRepository customerRepository) {
//		System.out.println("Setter Injection working!");
//		this.customerRepository = customerRepository;
//	}

	@Override
	public ArrayList<Customer> findAll() {
		return customerRepository.findAll();
	}
	
//	@Autowired //CONSTRUCTOR INJECTION
//	public CustomerServiceImpl(CustomerRepository customerRepository) {
//	System.out.println("Constructor Injection working!");
//	this.customerRepository = customerRepository;
//	}	
	
	
}