package com.api.workapp.model.workout;


import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;


// Removed MongoDB @Document annotation/import to avoid unresolved type when
// Spring Data MongoDB is not available on the classpath.
@Document(collection = "Exercise")
public class Exercise {

    public enum MuscleGroup {
        CHEST,
        BACK,
        LEGS,
        ARMS,
        SHOULDERS,
        CORE,
        FULLBODY
    }

    public enum EquipmentType {
        BARBELL,
        DUMBBELL,
        BODYWEIGHT,
        MACHINE,
        CABLE,
        KETTLEBELL,
        RESISTANCEBAND,
        OTHER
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
    @Field
    private boolean isExerciseActive;

    public Exercise() {}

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

    public boolean isExerciseActive() {
        return isExerciseActive;
    }

    public void setExerciseActive(boolean isExerciseActive) {
        this.isExerciseActive = isExerciseActive;
    }
}
