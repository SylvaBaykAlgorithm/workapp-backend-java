package com.api.workapp.controller.WorkoutController;

import com.api.workapp.model.workout.Exercise;
import com.api.workapp.service.workoutService.ExerciseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/exercise")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }   

    @PutMapping("/")
    public Exercise doCreateExercise(@RequestBody Exercise exercise) {
        return exerciseService.saveExercise(exercise);
    }

    @GetMapping("/")
    public List<Exercise> getAllExercises() {
        return exerciseService.getAllExercises();
    }

    @GetMapping("/{exerciseID}")
    public Exercise getExerciseById(@PathVariable String exerciseID) {
        return exerciseService.getExerciseById(exerciseID);
    }

    @DeleteMapping("/{exerciseID}")
    public void deleteExercise(@PathVariable String exerciseID) {
        exerciseService.deleteExercise(exerciseID);
    }

    @PostMapping("/")
    public Exercise updateExercise(@RequestBody Exercise exercise) {
        return exerciseService.updateExercise(exercise);
    }
}