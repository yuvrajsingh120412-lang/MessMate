package com.messmate.app.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="users")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="user_type")
public abstract class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=100) private String name;
    @Column(nullable=false,unique=true,length=140) private String email;
    @Column(nullable=false) private String password;
    protected User() {}
    protected User(String name,String email,String password){this.name=name;this.email=email;this.password=password;}
    public abstract String getRole();
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    @JsonIgnore public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
}
