package com.BankManagement.BMSystem.service.ServiceImpl;

import com.BankManagement.BMSystem.entity.Address;
import com.BankManagement.BMSystem.repository.AddressRepository;
import com.BankManagement.BMSystem.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    AddressRepository addressRepository;

    @Override
    public Address addAddress(Address address) {
        return addressRepository.save(address);
    }

    @Override
    public List<Address> findAllAddress() {
        return addressRepository.findAll();

    }
}
