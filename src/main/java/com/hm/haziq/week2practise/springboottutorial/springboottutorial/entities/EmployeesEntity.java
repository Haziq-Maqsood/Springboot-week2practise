package com.hm.haziq.week2practise.springboottutorial.springboottutorial.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Employees")//if we will not write this the classname will be used as table name
public class EmployeesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)// it will auto increment id and also take care of what type increment should use
    private long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate dateOfJoining;
    private boolean isActive;
}
