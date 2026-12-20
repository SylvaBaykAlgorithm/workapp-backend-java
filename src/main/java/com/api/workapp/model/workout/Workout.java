package com.api.workapp.model.workout;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

@Document(collection = "Workout")
public class Workout {

    @Id
    private String workoutID;
    private String workoutName;
    private Integer sets;
    private Integer reps;
    public String getWorkoutID() {
        return workoutID;
    }
    public void setWorkoutID(String workoutID) {
        this.workoutID = workoutID;
    }
    public String getWorkoutName() {
        return workoutName;
    }
    public void setWorkoutName(String workoutName) {
        this.workoutName = workoutName;
    }
    public Integer getSets() {
        return sets;
    }
    public void setSets(Integer sets) {
        this.sets = sets;
    }
    public Integer getReps() {
        return reps;
    }
    public void setReps(Integer reps) {
        this.reps = reps;
    }

    

}
