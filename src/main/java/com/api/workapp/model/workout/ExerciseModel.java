package com.api.workapp.model.workout;


import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;


// Removed MongoDB @Document annotation/import to avoid unresolved type when
// Spring Data MongoDB is not available on the classpath.
@Document(collection = "ExerciseModel")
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

    @Id
    private String exerciseID;
    @Field
    private String exerciseName;
    @Field
    private MuscleGroup targetMuscleGroup;
    @Field
    private EquipmentType equipmentType;
    @Field
    private String exerciseDateCreated;

    // Private default constructor; use Builder to construct instances
    public ExerciseModel() {}

    // Builder to avoid many constructor overloads and long argument lists
    // public static class Builder {
    //     private final ExerciseModel instance = new ExerciseModel();

    //     public Builder exerciseID(String exerciseID) { instance.exerciseID = exerciseID; return this; }
    //     public Builder exerciseName(String exerciseName) { instance.exerciseName = exerciseName; return this; }
    //     public Builder targetMuscleGroup(MuscleGroup targetMuscleGroup) { instance.targetMuscleGroup = targetMuscleGroup; return this; }
    //     public Builder equipmentType(EquipmentType equipmentType) { instance.equipmentType = equipmentType; return this; }
    //     public Builder exerciseSets(ExerciseSetModel[] exerciseSets) { instance.exerciseSets = exerciseSets; return this; }
    //     public Builder workoutDificultyLevel(String workoutDificultyLevel) { instance.workoutDificultyLevel = workoutDificultyLevel; return this; }
    //     public Builder dateCreated(String dateCreated) { instance.dateCreated = dateCreated; return this; }

    //     public ExerciseModel build() { return instance; }
    // }

    public String getExerciseDateCreated() {
        return exerciseDateCreated;
    }

    public void setExerciseDateCreated(String exerciseDateCreated) {
        this.exerciseDateCreated = exerciseDateCreated;
    }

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
}
