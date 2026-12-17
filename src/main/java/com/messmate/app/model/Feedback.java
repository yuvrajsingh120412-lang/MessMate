package com.messmate.app.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="feedback",uniqueConstraints=@UniqueConstraint(name="uq_feedback_user_meal_day",columnNames={"student_id","meal_id","feedback_date"}))
public class Feedback {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="student_id",nullable=false) private Student student;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="meal_id",nullable=false) private Meal meal;
    @Column(name="feedback_date",nullable=false) private LocalDate feedbackDate=LocalDate.now();
    @Column(length=1000) private String comment;
    @OneToMany(mappedBy="feedback",cascade=CascadeType.ALL,orphanRemoval=true) private List<Rating> ratings=new ArrayList<>();
    public Feedback(){}
    public Feedback(Student student,Meal meal,LocalDate feedbackDate,String comment){this.student=student;this.meal=meal;this.feedbackDate=feedbackDate;this.comment=comment;}
    public double getOverallRating(){return ratings.stream().filter(r->"OVERALL".equals(r.getCategory())).mapToInt(Rating::getScore).average().orElse(0);}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Student getStudent(){return student;} public void setStudent(Student student){this.student=student;}
    public Meal getMeal(){return meal;} public void setMeal(Meal meal){this.meal=meal;}
    public LocalDate getFeedbackDate(){return feedbackDate;} public void setFeedbackDate(LocalDate feedbackDate){this.feedbackDate=feedbackDate;}
    public String getComment(){return comment;} public void setComment(String comment){this.comment=comment;}
    public List<Rating> getRatings(){return ratings;} public void setRatings(List<Rating> ratings){this.ratings=ratings;}
}
