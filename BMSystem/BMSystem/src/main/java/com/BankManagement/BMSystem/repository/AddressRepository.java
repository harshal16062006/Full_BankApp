package com.BankManagement.BMSystem.repository;

import com.BankManagement.BMSystem.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address , Long> {
}
