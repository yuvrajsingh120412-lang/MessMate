package com.messmate.app.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity @DiscriminatorValue("STUDENT")
public class Student extends User {
    private String studentNumber;
    protected Student(){}
    public Student(String name,String email,String password,String studentNumber){super(name,email,password);this.studentNumber=studentNumber;}
    @Override public String getRole(){return "STUDENT";}
    public String getStudentNumber(){return studentNumber;} public void setStudentNumber(String studentNumber){this.studentNumber=studentNumber;}
}
