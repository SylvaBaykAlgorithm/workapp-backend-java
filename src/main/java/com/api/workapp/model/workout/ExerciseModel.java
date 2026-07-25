package com.api.workapp.model.workout;

// Removed MongoDB @Document annotation/import to avoid unresolved type when
// Spring Data MongoDB is not available on the classpath.
public class ExerciseModel {

public enum MuscleGroup {
    CHEST,
    BACK,
    LEGS,
    ARMS,
    SHOULDERS,
    CORE
}
public enum EquipmentType {
    BARBELL,
    DUMBBELL,
    BODYWEIGHT,
    MACHINE,
    CABLE,
}

    private String exerciseID;
    private String exerciseName;
    private MuscleGroup targetMuscleGroup;
    private EquipmentType equipmentType;
    private ExerciseSetModel[] exerciseSets;
    private String workoutDificultyLevel;

    public String getExerciseID() {
        return exerciseID;
    }

    public void setExerciseID(String exerciseID) {
        this.exerciseID = exerciseID;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public MuscleGroup getTargetMuscleGroup() {
        return targetMuscleGroup;
    }

    public void setTargetMuscleGroup(MuscleGroup targetMuscleGroup) {
        this.targetMuscleGroup = targetMuscleGroup;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }

    public ExerciseSetModel[] getExerciseSets() {
        return exerciseSets;
    }

    public void setExerciseSets(ExerciseSetModel[] exerciseSets) {
        this.exerciseSets = exerciseSets;
    }

    public String getWorkoutDificultyLevel() {
        return workoutDificultyLevel;
    }

    public void setWorkoutDificultyLevel(String workoutDificultyLevel) {
        this.workoutDificultyLevel = workoutDificultyLevel;
    }
}
