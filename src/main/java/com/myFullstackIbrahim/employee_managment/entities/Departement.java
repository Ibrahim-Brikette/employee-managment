package com.myFullstackIbrahim.employee_managment.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "departement")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Departement {
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    private UUID id;

    @Column(name = "departement_name", length = 100, nullable = false, unique = true)
    private String name;

}
