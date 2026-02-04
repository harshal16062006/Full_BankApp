package com.BankManagement.BMSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
@Table(name = "customers")

public class Customer {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, max = 50, message = "Name must be between 3 to 50 characters")
    private String name;

    @NotBlank(message = "Email cannot be Empty")
    @Email(message = "Email format is Invalide")
    private String email;

    @NotNull(message = "Mobile number is required")
//  @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 Digits")
    private Long mobileNo;

    @NotNull(message = "Address is mandatory")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private Address address;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(Long mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    //    @Column(nullable = false)
//    private Boolean active = true;
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
}
