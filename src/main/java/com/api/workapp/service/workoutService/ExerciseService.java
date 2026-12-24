package com.api.workapp.service.workoutService;

import org.springframework.stereotype.Service;
import com.api.workapp.repo.workoutRepo.ExerciseRepo;
import com.api.workapp.model.workout.Exercise;
import java.util.Optional;
import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepo exerciseRepo;

    public ExerciseService(ExerciseRepo exerciseRepo) {
        this.exerciseRepo = exerciseRepo;
    }

    public Exercise saveExercise(Exercise exercise) {
        try {
            if(exercise.getExerciseName() != null && !exercise.getExerciseName().isBlank()) {
                return exerciseRepo.CreateExercise(exercise);
            } else {
                throw new RuntimeException("Exercise name cannot be null or blank");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error saving exercise", e);
        }
    }

    public Exercise getExerciseById(String exerciseID) {
        try {
            Optional<Exercise> exercise = exerciseRepo.findById(exerciseID);
            if(exercise.isPresent()) {
                return exercise.get();
            } else {
                throw new RuntimeException("Exercise not found with ID: " + exerciseID);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving exercise with ID: " + exerciseID, e);
        }
    }

    public List<Exercise> getAllExercises() {
        return exerciseRepo.findAll();
    }

    public void deleteExercise(String exerciseID) {
        try {
            Optional<Exercise> exercise = exerciseRepo.findById(exerciseID);
            if(exercise.isPresent()) {
                exerciseRepo.DeleteExercise(exerciseID);
            } else {
                throw new RuntimeException("Exercise not found with ID: " + exerciseID);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error deleting exercise with ID: " + exerciseID, e);
        }
    }

    public Exercise updateExercise(Exercise updatedExercise) {
        try {
            return exerciseRepo.UpdateExercise(updatedExercise,updatedExercise.getExerciseID());
        } catch (Exception e) {
            throw new RuntimeException("Error updating exercise with ID: " + updatedExercise.getExerciseID(), e);
        }
    }   

}

