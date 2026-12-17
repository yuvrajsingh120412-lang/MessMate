package com.messmate.app.controller;

import com.messmate.app.model.Feedback;
import com.messmate.app.model.Meal;
import com.messmate.app.service.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class ApiController {
    private final MealService mealService;private final FeedbackService feedbackService;private final UserService userService;
    public ApiController(MealService mealService,FeedbackService feedbackService,UserService userService){this.mealService=mealService;this.feedbackService=feedbackService;this.userService=userService;}
    public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
    public record FeedbackRequest(@NotNull Long studentId,@NotNull Long mealId,@NotNull Map<String,Integer> ratings,String comment){}
    @PostMapping("/auth/login") public Map<String,Object> login(@Valid @RequestBody LoginRequest r){return call(()->userService.login(r.email(),r.password()));}
    @GetMapping("/meals") public List<Meal> meals(@RequestParam(defaultValue="false") boolean today){return today?mealService.todaysMeals():mealService.all();}
    @PostMapping("/meals") @ResponseStatus(HttpStatus.CREATED) public Meal addMeal(@Valid @RequestBody Meal meal){return mealService.save(meal);}
    @PutMapping("/meals/{id}") public Meal editMeal(@PathVariable Long id,@RequestBody Meal meal){Meal old=call(()->mealService.find(id));old.setName(meal.getName());old.setCategory(meal.getCategory());old.setMenuItems(meal.getMenuItems());old.setImageUrl(meal.getImageUrl());old.setServingTime(meal.getServingTime());return mealService.save(old);}
    @DeleteMapping("/meals/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void removeMeal(@PathVariable Long id){call(()->{mealService.delete(id);return null;});}
    @GetMapping("/feedback") public List<Feedback> feedback(@RequestParam(required=false) String category){return feedbackService.all(category);}
    @PostMapping("/feedback") @ResponseStatus(HttpStatus.CREATED) public Feedback submit(@Valid @RequestBody FeedbackRequest r){return call(()->feedbackService.submit(r.studentId(),r.mealId(),r.ratings(),r.comment()));}
    private <T>T call(java.util.function.Supplier<T> action){try{return action.get();}catch(IllegalArgumentException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());}}
}
