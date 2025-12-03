
	package com.scholarship.model;

	public class Student {
	    private int id;
	    private String name;
	    private double marks;
	    private String scholarshipStatus; // "Eligible" or "Not Eligible"

	    // No-argument constructor
	    public Student() {
	        super();
	    }

	    // Parameterized constructor
	    public Student(int id, String name, double marks, String scholarshipStatus) {
	        super();
	        this.id = id;
	        this.name = name;
	        this.marks = marks;
	        this.scholarshipStatus = scholarshipStatus;
	    }

	    // Getters and Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public double getMarks() { return marks; }
	    public void setMarks(double marks) { this.marks = marks; }

	    public String getScholarshipStatus() { return scholarshipStatus; }
	    public void setScholarshipStatus(String scholarshipStatus) { this.scholarshipStatus = scholarshipStatus; }

	    // toString method
	    @Override
	    public String toString() {
	        return "Student [id=" + id + ", name=" + name + ", marks=" + marks 
	                + ", scholarshipStatus=" + scholarshipStatus + "]";
	    }
	}



