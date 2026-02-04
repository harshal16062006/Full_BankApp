package com.BankManagement.BMSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Long id;

    @NotBlank(message = "Street is mandatory ")
    @Size(min = 3, max = 50, message = "Size must be 3 to 50 characters")
    private  String street;
    @NotBlank(message = "landmark is mandatory ")
    @Size(min = 3, max = 50, message = "Size must be 3 to 50 Characters")
    private String landmark;
    @NotBlank(message = "City name mention mandatory")
    @Size(min = 2, max = 30, message = "City name must be 2 to 30 Characters ")
    private String city;
    @NotNull(message = "Pin code is mandatory ")
    private Integer pinCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getPinCode() {
        return pinCode;
    }

    public void setPinCode(Integer pinCode) {
        this.pinCode = pinCode;
    }
}
