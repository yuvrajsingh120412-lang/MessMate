package com.messmate.app.service;

import com.messmate.app.model.Meal;
import com.messmate.app.repository.MealRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class MealService {
    private final MealRepository meals;
    public MealService(MealRepository meals){this.meals=meals;}
    public List<Meal> todaysMeals(){return meals.findByMealDate(LocalDate.now());}
    public List<Meal> all(){return meals.findAll();}
    public Meal save(Meal meal){if(meal.getMealDate()==null)meal.setMealDate(LocalDate.now());return meals.save(meal);}
    public void delete(Long id){if(!meals.existsById(id))throw new IllegalArgumentException("Meal not found");meals.deleteById(id);}
    public Meal find(Long id){return meals.findById(id).orElseThrow(()->new IllegalArgumentException("Meal not found"));}
}
