package com.golfclub.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String memberName;

    @NotBlank(message = "Address is required")
    private String memberAddress;

    @Email(message = "Email is invalid")
    @NotBlank(message = "Email is required")
    private String memberEmailAddress;

    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String memberPhoneNumber;

    @NotNull(message = "Start date is required")
    private LocalDate startDateOfMembership;

    @Min(value = 1, message = "Duration must be at least 1 year")
    private int durationOfMembership;

    @ManyToMany(mappedBy = "participants")
    private Set<Tournament> tournaments = new HashSet<>();

    // Getters
    public String getMemberName() {
        return memberName;
    }

    public Set<Tournament> getTournaments() {
        return tournaments;
    }

    // Add all other getters and setters as needed
}
