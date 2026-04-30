package com.myFullstackIbrahim.employee_managment.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "leave_request")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LeaveRequest {
    @Column(name = "start_date", nullable = false)
    private Date startDate;
    @Column(name = "end_date", nullable = false)
    private Date endDate;
    @Column(name = "reason", nullable = false)
    private String reason;
    @Column(name = "status", length = 20, nullable = false)
    private String status;
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    //entityname_reference
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    public UUID getEmployee() {
        return employee.getId();
    }


}
