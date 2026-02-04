package com.BankManagement.BMSystem.controller;

import com.BankManagement.BMSystem.entity.Address;
import com.BankManagement.BMSystem.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
public class AddressController {
    @Autowired
    AddressService addressService;

    @PostMapping
    public Address addAddress(@Valid @RequestBody Address address){
        return addressService.addAddress(address);
    }

    @GetMapping
    public List<Address> findAddressDetails(){
        return addressService.findAllAddress();
    }

}
