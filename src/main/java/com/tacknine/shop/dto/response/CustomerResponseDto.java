package com.tacknine.shop.dto.response;

public class CustomerResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private int totalOrders;

    public CustomerResponseDto() {}

    public CustomerResponseDto(Long id, String name, String email, String phone, int totalOrders) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.totalOrders = totalOrders;
    }

    // getters & setters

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }
}