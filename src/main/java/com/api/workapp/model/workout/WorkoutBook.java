package com.api.workapp.model.workout;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;

// @Document(collection = "WorkoutBook")
public class WorkoutBook {

    private Integer timeframe;
    // @Id
    private String workoutBookID;
    private String clientId;
    private String WorkoutCoachId;
    private ArrayList<WorkoutList> workouts;


    public WorkoutBook() {
    }

    public WorkoutBook(Integer timeframe, String workoutBookID, String clientId, String workoutCoachId, ArrayList<WorkoutList> workouts) {
        this.timeframe = timeframe;
        this.workoutBookID = workoutBookID;
        this.clientId = clientId;
        WorkoutCoachId = workoutCoachId;
        this.workouts = workouts;
    }

    public Integer getTimeframe() {
        return timeframe;
    }

    public void setTimeframe(Integer timeframe) {
        this.timeframe = timeframe;
    }

    public String getWorkoutBookID() {
        return workoutBookID;
    }

    public void setWorkoutBookID(String workoutBookID) {
        this.workoutBookID = workoutBookID;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getWorkoutCoachId() {
        return WorkoutCoachId;
    }

    public void setWorkoutCoachId(String workoutCoachId) {
        WorkoutCoachId = workoutCoachId;
    }

    public ArrayList<WorkoutList> getWorkouts() {
        return workouts;
    }

    public void setWorkouts(ArrayList<WorkoutList> workouts) {
        this.workouts = workouts;
    }
}
