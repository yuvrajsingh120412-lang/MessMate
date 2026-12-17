package com.messmate.app.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="meals")
public class Meal {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=80) private String name;
    @Column(nullable=false,length=30) private String category;
    @Column(nullable=false,length=500) private String menuItems;
    private String imageUrl;
    private String servingTime;
    @Column(nullable=false) private LocalDate mealDate=LocalDate.now();
    @JsonIgnore @OneToMany(mappedBy="meal",cascade=CascadeType.ALL,orphanRemoval=true) private List<Feedback> feedback=new ArrayList<>();
    public Meal(){}
    public Meal(String name,String category,String menuItems,String imageUrl,String servingTime,LocalDate mealDate){this.name=name;this.category=category;this.menuItems=menuItems;this.imageUrl=imageUrl;this.servingTime=servingTime;this.mealDate=mealDate;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getMenuItems(){return menuItems;} public void setMenuItems(String menuItems){this.menuItems=menuItems;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String imageUrl){this.imageUrl=imageUrl;}
    public String getServingTime(){return servingTime;} public void setServingTime(String servingTime){this.servingTime=servingTime;}
    public LocalDate getMealDate(){return mealDate;} public void setMealDate(LocalDate mealDate){this.mealDate=mealDate;}
    public List<Feedback> getFeedback(){return feedback;} public void setFeedback(List<Feedback> feedback){this.feedback=feedback;}
}
