// package com.api.workapp.controller.WorkoutController;

// import com.api.workapp.model.workout.ExerciseModel;
// import com.api.workapp.service.workoutService.ExerciseService;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.beans.factory.annotation.Autowired;



// @RestController
// @CrossOrigin(origins = "*", allowedHeaders = "*")
// @RequestMapping("/exercise")
// public class ExerciseController {


//     @Autowired
//     private ExerciseService exerciseService;


//     @PostMapping
//     public ExerciseModel doCreateExercise(@RequestBody ExerciseModel exerciseModel) {
//         return exerciseService.saveExercise(exerciseModel);
//     }

//     @GetMapping
//     public ExerciseModel[] getAllExercises() {
//         return exerciseService.getAllExercises();
//     }


// }