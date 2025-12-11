package com.example.legacy.model;

import java.time.LocalDate;

public class Customer {

    private String id;
    private String name;
    private String tier; // "SILVER", "GOLD", "PLATINUM"
    private LocalDate dateOfBirth;
    private boolean active;

    public Customer(String id, String name, String tier, LocalDate dateOfBirth, boolean active) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.dateOfBirth = dateOfBirth;
        this.active = active;
    }

    public Customer() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        // TODO: validate ID format
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        // TODO: maybe trim, handle null, etc.
        this.name = name;
    }

    public String getTier() {
        return tier;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Customer{" +
               "id='" + id + '\'' +
               ", name='" + name + '\'' +
               ", tier='" + tier + '\'' +
               ", dateOfBirth=" + dateOfBirth +
               ", active=" + active +
               '}';
    }
}
