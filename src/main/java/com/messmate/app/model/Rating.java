package com.messmate.app.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity @Table(name="ratings",uniqueConstraints=@UniqueConstraint(name="uq_rating_category",columnNames={"feedback_id","category"}))
public class Rating {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @JsonIgnore @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="feedback_id",nullable=false) private Feedback feedback;
    @Column(nullable=false,length=30) private String category;
    @Column(nullable=false) private int score;
    public Rating(){}
    public Rating(Feedback feedback,String category,int score){this.feedback=feedback;this.category=category;this.score=score;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Feedback getFeedback(){return feedback;} public void setFeedback(Feedback feedback){this.feedback=feedback;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public int getScore(){return score;} public void setScore(int score){this.score=score;}
}
