// package com.api.workapp.repo.workoutRepo;

// import com.api.workapp.model.workout.ExerciseModel;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import org.springframework.stereotype.Repository;
// import java.time.LocalDate;
// import java.util.UUID;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;

// @Repository
// public interface ExerciseModelRepo extends MongoRepository<ExerciseModel, String> {

//     Logger LOGGER = LoggerFactory.getLogger(ExerciseModelRepo.class);

//     default String generateExerciseId() {
//         return UUID.randomUUID().toString().replace("-", "").substring(0, 12);
//     }

//     default String createExerciseId() {
//         try {
//             String exerciseID = generateExerciseId();
//             while (existsById(exerciseID)) {
//                 exerciseID = generateExerciseId();
//             }
//             return exerciseID;
//         } catch (Exception e) {
//             LOGGER.error("Error generating unique exerciseID: {}", e.getMessage(), e);
//             throw new RuntimeException("Error generating unique exerciseID", e);
//         }
//     }

//     default ExerciseModel saveExercise(ExerciseModel exerciseModel) {
//         if (exerciseModel.getExerciseDateCreated() == null || exerciseModel.getExerciseDateCreated().isBlank()) {
//             exerciseModel.setExerciseDateCreated(LocalDate.now().toString());
//         }
//         if (exerciseModel.getExerciseID() == null || exerciseModel.getExerciseID().isBlank()) {
//             exerciseModel.setExerciseID(createExerciseId());
//         }
//         return save(exerciseModel);
//     }

//     default ExerciseModel findByExerciseID(String exerciseID) {
//         return findById(exerciseID).orElse(null);
//     }


// }
