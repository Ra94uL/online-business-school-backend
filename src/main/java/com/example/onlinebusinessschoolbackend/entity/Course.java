package com.example.onlinebusinessschoolbackend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer id;

    @Column(name = "course_code", unique = true, length = 30)
    private String courseCode;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private Double duration;

    @Column(nullable = false)
    private Double price;

    @Column(name = "image_url", length = 300)
    private String imageUrl;

    @Column(name = "duration_unit", length = 50)
    private String durationUnit;

    @Column(insertable = false, updatable = false)
    private LocalDateTime created;

    // Spring's naming strategy would map "lastUpdate" to last_update; MySQL column names are case-insensitive
    @Column(name = "lastupdate", insertable = false, updatable = false)
    private LocalDateTime lastUpdate;

    protected Course() {
    }

    public Course(String courseCode, String title, String description, Double duration,
                  String durationUnit, Double price, String imageUrl) {
        this.courseCode = courseCode;
        this.title = title;
        this.description = description;
        this.duration = duration;
        this.durationUnit = durationUnit;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public Integer getId() { return id; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getDurationUnit() { return durationUnit; }
    public void setDurationUnit(String durationUnit) { this.durationUnit = durationUnit; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public LocalDateTime getCreated() { return created; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
}
