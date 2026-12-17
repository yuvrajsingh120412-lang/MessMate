package com.messmate.app.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity @DiscriminatorValue("ADMIN")
public class Admin extends User {
    private String department;
    protected Admin(){}
    public Admin(String name,String email,String password,String department){super(name,email,password);this.department=department;}
    @Override public String getRole(){return "ADMIN";}
    public String getDepartment(){return department;} public void setDepartment(String department){this.department=department;}
}
