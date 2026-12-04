package com.smartlms.model;

public class Course {
    private long id;
    private String title;
    private String description;
    private String instructor;

    public Course(long id, String title, String description, String instructor) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.instructor = instructor;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getInstructor() { return instructor; }
}
