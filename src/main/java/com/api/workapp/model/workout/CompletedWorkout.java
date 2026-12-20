package com.api.workapp.model.workout;

public class CompletedWorkout {
    private String completedWorkoutID;
    private String workoutID;
    private String clientId;
    private String coachId;
    private CompletedExercise[] exercisesCompleted;

    public String getCompletedWorkoutID() {
        return completedWorkoutID;
    }

    public void setCompletedWorkoutID(String completedWorkoutID) {
        this.completedWorkoutID = completedWorkoutID;
    }

    public String getWorkoutID() {
        return workoutID;
    }

    public void setWorkoutID(String workoutID) {
        this.workoutID = workoutID;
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

    public CompletedExercise[] getExercisesCompleted() {
        return exercisesCompleted;
    }

    public void setExercisesCompleted(CompletedExercise[] exercisesCompleted) {
        this.exercisesCompleted = exercisesCompleted;
    }
}
