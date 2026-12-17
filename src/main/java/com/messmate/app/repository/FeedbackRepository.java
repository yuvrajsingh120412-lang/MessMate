package com.messmate.app.repository;
import com.messmate.app.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface FeedbackRepository extends JpaRepository<Feedback,Long> {
    boolean existsByStudentIdAndMealIdAndFeedbackDate(Long studentId,Long mealId,LocalDate date);
    List<Feedback> findAllByOrderByFeedbackDateDesc();
    List<Feedback> findByMealCategoryOrderByFeedbackDateDesc(String category);
}
