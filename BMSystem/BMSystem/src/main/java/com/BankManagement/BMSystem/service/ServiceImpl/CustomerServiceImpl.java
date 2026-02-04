package com.BankManagement.BMSystem.service.ServiceImpl;

import com.BankManagement.BMSystem.entity.Customer;
import com.BankManagement.BMSystem.repository.CustomerRepository;
import com.BankManagement.BMSystem.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class CustomerServiceImpl implements CustomerService{

    @Autowired
    CustomerRepository customerRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getByIdCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id"+customerId));
    }

    @Override
    public Customer editCustomerDetails(Long customerId, Customer customer) {
        Optional<Customer> opCustomer = customerRepository.findById(customerId);
        Customer dbCustomer = opCustomer.get();


            if(customer.getName()!=null){
                dbCustomer.setName(customer.getName());
            }
            if(customer.getEmail()!=null){
                dbCustomer.setEmail(customer.getEmail());
            }
            if(customer.getMobileNo() != null){
                dbCustomer.setMobileNo(customer.getMobileNo());
            }
            if(customer.getAddress() != null ){
            dbCustomer.setAddress(customer.getAddress());
        }

            return customerRepository.save(dbCustomer);
    }

    @Override
    public String deleteCustomer(Long customerId) {
        Customer opCustomer= customerRepository.findById(customerId)
                .orElseThrow(()-> new RuntimeException("Customer Not Found with id"+customerId));


        customerRepository.delete(opCustomer);

        return "Customer Deleted Successfully";


    }

    public Customer patchUser(Long id, Customer customer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Customer not Found with id"+id));

        // user not found case
        if ( customer == null) {
            return null;
        }

        // PATCH = फक्त non-null values update
        if (customer.getName() != null) {
            existingCustomer.setName(customer.getName());
        }

        if (customer.getEmail() != null) {
            existingCustomer.setEmail(customer.getEmail());
        }

        if (customer.getMobileNo() != null) {
            existingCustomer.setMobileNo(customer.getMobileNo());
        }
        if (customer.getAddress() != null) {
            existingCustomer.setAddress(customer.getAddress());
        }


        return customerRepository.save(existingCustomer);
    }
}


