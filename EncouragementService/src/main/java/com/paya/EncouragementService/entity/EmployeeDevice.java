package com.paya.EncouragementService.entity;


import jakarta.persistence.*;

@Entity
class EmployeeDevice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Employee employee;

    @ManyToOne
    private Device device;
}