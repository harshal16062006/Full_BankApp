package com.BankManagement.BMSystem.controller;

import com.BankManagement.BMSystem.entity.Customer;
import com.BankManagement.BMSystem.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @PostMapping
    public Customer addCustomerDetails(@Valid @RequestBody Customer customer){
        return customerService.addCustomer(customer);
    }

    @GetMapping("/{id}")
    public Customer getByIdCustomer(@PathVariable Long id){
        return customerService.getByIdCustomer(id);
    }

    @GetMapping
    public List<Customer> getAllCustomer(){
        return customerService.getAllCustomer();
    }

    @PutMapping("/{id}")
    public Customer editCustomer(@PathVariable Long id, @RequestBody Customer customer){
        return customerService.editCustomerDetails(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id){
        return customerService.deleteCustomer(id);
    }

    @PatchMapping("/{id}")
    public Customer patchUser(
            @PathVariable Long id,
            @RequestBody Customer customer) {
        return customerService.patchUser(id,customer);

    }
}


