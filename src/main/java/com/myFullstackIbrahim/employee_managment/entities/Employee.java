package com.myFullstackIbrahim.employee_managment.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;


//lombook generate automatically getters and setter do to the attonation
// in the compilation
@Entity
@Table(name = "employee")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Employee {
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    private UUID id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)

    private String lastName;

    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;

    @Column(name = "phone_number", nullable = false, unique = true, length = 15)

    private String phoneNumber;

    @Column(name = "hire_date", nullable = false)

    private LocalDate hireDate;

    @Column(name = "position", nullable = false)
    private String position;

    @Column(name = "is_verified", columnDefinition = "BOOLEAN DEFAULT FALSE", nullable = false)
    private boolean isVerified;

    @Column(name = "account_creation_token")
    private String accountCreationToken;

    //many employees to one departement
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // bel eager bach ylawej 3leha ou yjibha
    // be LAZY just bch yjiblek e champ elli 3ndek elli houwa UUID
    @JoinColumn(name = "departement_id", nullable = false)
//    @GeneratedValue(generator = "UUID")
//    @UuidGenerator => false
    @JsonProperty("departement_id")
    private Departement departmentId;

    public UUID getDepartmentId() {
        return departmentId.getId();
    }

    //    public Employee(UUID id, String firstName, String lastName, String email, String phoneNumber, LocalDate hireDate, String position, UUID departmentId) {
//        this.id = id;
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.email = email;
//        this.phoneNumber = phoneNumber;
//        this.hireDate = hireDate;
//        this.position = position;
//        this.departmentId = departmentId;
//    }

}
