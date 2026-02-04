package com.BankManagement.BMSystem.repository;

import com.BankManagement.BMSystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer , Long> {
}
