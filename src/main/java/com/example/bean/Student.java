package com.example.bean;

public class Student {
    private int rollNo;
    private String name;
    private String studentClass;

    public Student() {}

    public Student(int rollNo, String name, String studentClass) {
        this.rollNo = rollNo;
        this.name = name;
        this.studentClass = studentClass;
    }

    public int getRollNo() { 
    	return rollNo; 
    }
    public void setRollNo(int rollNo) { 
    	this.rollNo = rollNo; 
    }

    public String getName() { 
    	return name; 
    }
    public void setName(String name) { 
    	this.name = name; 
    }

    public String getStudentClass() { 
    	return studentClass; 
    }
    public void setStudentClass(String studentClass) { 
    	this.studentClass = studentClass; 
    }
}
