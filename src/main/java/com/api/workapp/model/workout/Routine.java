package com.api.workapp.model.workout;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Routine")
public class Routine {
    
    @Id
    private String routineID;
    private String routineName;
    private String coachId;
    private String clientId;
    private Workout[] workouts;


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
    public String getCoachId() {
        return coachId;
    }
    public void setCoachId(String coachId) {
        this.coachId = coachId;
    }
    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    public Workout[] getWorkouts() {
        return workouts;
    }
    public void setWorkouts(Workout[] workouts) {
        this.workouts = workouts;
    }
}
