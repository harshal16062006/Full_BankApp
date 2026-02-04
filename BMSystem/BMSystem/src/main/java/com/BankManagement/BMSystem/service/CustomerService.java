package com.BankManagement.BMSystem.service;

import com.BankManagement.BMSystem.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer addCustomer(Customer customer);

    List<Customer> getAllCustomer();

    Customer getByIdCustomer(Long customerId);

    Customer editCustomerDetails(Long customerId, Customer customer);

    String deleteCustomer(Long customerId);

   Customer patchUser(Long id, Customer customer);
}
