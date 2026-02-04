package com.BankManagement.BMSystem.service;

import com.BankManagement.BMSystem.entity.Address;

import java.util.List;

public interface AddressService {

    Address addAddress(Address address);
    List<Address> findAllAddress();
}
