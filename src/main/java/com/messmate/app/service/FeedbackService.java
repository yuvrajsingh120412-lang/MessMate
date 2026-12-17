package com.messmate.app.service;

import com.messmate.app.model.*;
import com.messmate.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;

@Service
public class FeedbackService {
    private static final List<String> ALLOWED=List.of("TASTE","FOOD QUALITY","HYGIENE","QUANTITY","OVERALL");
    private final FeedbackRepository feedbacks;private final MealRepository meals;private final UserRepository users;
    public FeedbackService(FeedbackRepository feedbacks,MealRepository meals,UserRepository users){this.feedbacks=feedbacks;this.meals=meals;this.users=users;}
    public List<Feedback> all(String category){return category==null||category.isBlank()?feedbacks.findAllByOrderByFeedbackDateDesc():feedbacks.findByMealCategoryOrderByFeedbackDateDesc(category);}
    @Transactional public Feedback submit(Long studentId,Long mealId,Map<String,Integer> ratings,String comment){
        if(feedbacks.existsByStudentIdAndMealIdAndFeedbackDate(studentId,mealId,LocalDate.now()))throw new IllegalArgumentException("You have already rated this meal today.");
        Student student=(Student)users.findById(studentId).orElseThrow(()->new IllegalArgumentException("Student not found"));Meal meal=meals.findById(mealId).orElseThrow(()->new IllegalArgumentException("Meal not found"));
        validate(ratings);Feedback feedback=new Feedback(student,meal,LocalDate.now(),comment);ratings.forEach((key,value)->feedback.getRatings().add(new Rating(feedback,key.toUpperCase(),value)));return feedbacks.save(feedback);
    }
    private void validate(Map<String,Integer> ratings){if(ratings==null||ratings.size()!=5)throw new IllegalArgumentException("All five rating categories are required.");for(var entry:ratings.entrySet())if(!ALLOWED.contains(entry.getKey().toUpperCase())||entry.getValue()==null||entry.getValue()<1||entry.getValue()>5)throw new IllegalArgumentException("Ratings must be between one and five stars.");}
}
