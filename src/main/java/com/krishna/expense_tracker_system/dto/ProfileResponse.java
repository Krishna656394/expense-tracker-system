package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProfileResponse {

    private final Long id;

    private final String name;

    private final String email;

    private final String mobile;

    private final String gender;

    private final LocalDate dob;

    private final String city;

    private final BigDecimal monthlyBudget;

    public ProfileResponse(Long id,
                           String name,
                           String email,
                           String mobile,
                           String gender,
                           LocalDate dob,
                           String city,
                           BigDecimal monthlyBudget) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.gender = gender;
        this.dob = dob;
        this.city = city;
        this.monthlyBudget = monthlyBudget;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getCity() {
        return city;
    }

    public BigDecimal getMonthlyBudget() {
        return monthlyBudget;
    }
}
