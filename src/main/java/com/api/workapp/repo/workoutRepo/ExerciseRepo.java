package com.api.workapp.repo.workoutRepo;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.ArrayList;

import com.api.workapp.model.workout.Exercise;


public interface ExerciseRepo extends MongoRepository<Exercise, String> {

    default public Exercise CreateExercise(Exercise exercise) {
        try {
            if (exercise.getExerciseName() != null && !exercise.getExerciseName().isBlank()) {
            exercise.setExerciseDateCreated(java.time.LocalDate.now().toString());
            exercise.setExerciseID(java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12));
            exercise.setExerciseActive(true);
            return save(exercise);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error creating exercise", e);
        } 
        return null;
    }

    default public Exercise UpdateExercise(Exercise exercise, String exerciseID) {
        try {
            if (exerciseID != null && !exerciseID.isBlank()) {;
                    Exercise existingExercise = findById(exerciseID).get();
                    if (existingExercise != null) {
                        Exercise newExercise = FilterExercise(existingExercise, exercise);
                        if (newExercise == null) {
                            throw new RuntimeException("Exercise not found for update");
                        }
                        return save(newExercise);
                    }
                
            }
        } catch (Exception e) {
            throw new RuntimeException("Error updating exercise", e);
        }
        return null;
    }
    default public void DeleteExercise(String exerciseID) {
        try {
            if (exerciseID != null && !exerciseID.isBlank()) {
                Exercise exercise = findById(exerciseID).orElse(null);
                if (exercise != null) {
                    exercise.setExerciseActive(false);
                    save(exercise);
                } else {
                    throw new RuntimeException("Exercise not found for deletion");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error deleting exercise", e);
        }
    }

    default public ArrayList<Exercise> GetAllExercises() {
        try {
            return (ArrayList<Exercise>) findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error getting all exercises", e);
        }
    }

    default public Exercise FilterExercise(Exercise existingExercise, Exercise newExercise){
        Exercise exercise = existingExercise;
        if (newExercise.getExerciseName() != null && !newExercise.getExerciseName().isBlank()) {
            exercise.setExerciseName(newExercise.getExerciseName());
        }
        if (newExercise.getTargetMuscleGroup() != null) {
            exercise.setTargetMuscleGroup(newExercise.getTargetMuscleGroup());
        }
        if (newExercise.getEquipmentType() != null) {
            exercise.setEquipmentType(newExercise.getEquipmentType());
        }
        return exercise;
    };

    default public Exercise GetExerciseByName(String exerciseName) {
        try {
            return findAll().stream()
                    .filter(exercise -> exercise.getExerciseName() != null && exercise.getExerciseName().equals(exerciseName))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            throw new RuntimeException("Error getting exercise by name", e);
        }
    }
}


