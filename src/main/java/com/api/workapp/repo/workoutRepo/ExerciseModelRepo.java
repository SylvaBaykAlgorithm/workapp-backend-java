package com.api.workapp.repo.workoutRepo;

import com.api.workapp.model.workout.ExerciseModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface ExerciseModelRepo extends MongoRepository<ExerciseModel, String> {

    default String generateExerciseId() {
        String exerciseID = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }

    default String createExerciseId() {
        String exerciseID = generateExerciseId();
        while (existsById(exerciseID)) {
            exerciseID = generateExerciseId();
                }
        return exerciseID;
    }

    default ExerciseModel saveExercise(ExerciseModel exerciseModel) {
        if (exerciseModel.getExerciseDateCreated() == null || exerciseModel.getExerciseDateCreated().isBlank()) {
            exerciseModel.setExerciseDateCreated(LocalDate.now().toString());
        }
        if (exerciseModel.getExerciseID() == null || exerciseModel.getExerciseID().isBlank()) {
            exerciseModel.setExerciseID(createExerciseId());
        }
        return save(exerciseModel);
    }

    // Custom query methods can be defined here if needed
}
