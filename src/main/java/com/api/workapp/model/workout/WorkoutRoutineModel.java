package com.api.workapp.model.workout;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;

// @Document(collection = "WorkoutBook")
public class WorkoutRoutineModel {
    
    // @Id
    private String routineID;
    private String routineName;
    private ArrayList<ExerciseModel> exercises;

    public String getRoutineID() {
        return routineID;
    }

    public void setRoutineID(String routineID) {
        this.routineID = routineID;
    }

    public String getRoutineName() {
        return routineName;
    }

    public void setRoutineName(String routineName) {
        this.routineName = routineName;
    }

    public ArrayList<ExerciseModel> getExercises() {
        return exercises;
    }

    public void setExercises(ArrayList<ExerciseModel> exercises) {
        this.exercises = exercises;
    }



}
