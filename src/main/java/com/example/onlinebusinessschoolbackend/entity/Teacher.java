package com.example.onlinebusinessschoolbackend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Teacher")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "teacher_id")
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Column(nullable = false, length = 100)
    private String subject;

    @Column(nullable = false, length = 100)
    private String country;

    @Column(insertable = false, updatable = false)
    private LocalDateTime created;

    @Column(name = "lastupdate", insertable = false, updatable = false)
    private LocalDateTime lastUpdate;

    protected Teacher() {
    }

    public Teacher(String name, String phoneNumber, String subject, String country) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.subject = subject;
        this.country = country;
    }

    public Integer getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public LocalDateTime getCreated() { return created; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
}
