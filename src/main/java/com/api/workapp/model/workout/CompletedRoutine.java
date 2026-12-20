package com.api.workapp.model.workout;

public class CompletedRoutine {
    
    private String completedRoutineID;
    private String routineID;
    private String clientId;
    private String coachId;
    private CompletedWorkout[] workoutsCompleted;

    public CompletedRoutine() {
    }

    public String getCompletedRoutineID() {
        return completedRoutineID;
    }
    public void setCompletedRoutineID(String completedRoutineID) {
        this.completedRoutineID = completedRoutineID;
    }
    public String getRoutineID() {
        return routineID;
    }
    public void setRoutineID(String routineID) {
        this.routineID = routineID;
    }
    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    public String getCoachId() {
        return coachId;
    }
    public void setCoachId(String coachId) {
        this.coachId = coachId;
    }
    public CompletedWorkout[] getWorkoutsCompleted() {
        return workoutsCompleted;
    }
    public void setWorkoutsCompleted(CompletedWorkout[] workoutsCompleted) {
        this.workoutsCompleted = workoutsCompleted;
    }
}
