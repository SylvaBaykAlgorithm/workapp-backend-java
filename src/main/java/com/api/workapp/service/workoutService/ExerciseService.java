// package com.api.workapp.service.workoutService;

// import org.springframework.stereotype.Service;
// import com.api.workapp.repo.workoutRepo.ExerciseModelRepo;
// import com.api.workapp.model.workout.ExerciseModel;
// import org.springframework.beans.factory.annotation.Autowired;
// import java.time.LocalDate;

// @Service
// public class ExerciseService {

//     @Autowired
//     private ExerciseModelRepo exerciseModelRepo;

//     public ExerciseModel saveExercise(ExerciseModel exerciseModel) {
//         if (exerciseModel.getExerciseDateCreated() == null || exerciseModel.getExerciseDateCreated().isBlank()) {
//             exerciseModel.setExerciseDateCreated(LocalDate.now().toString());
//         }
//         return exerciseModelRepo.saveExercise(exerciseModel);
//     }

//     public ExerciseModel getExerciseById(String exerciseID) {
//         return exerciseModelRepo.findByExerciseID(exerciseID);
//     }

//     public ExerciseModel[] getAllExercises() {
//         return exerciseModelRepo.findAll().toArray(new ExerciseModel[0]);
//     }
// }

