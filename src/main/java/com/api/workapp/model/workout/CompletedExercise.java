package com.api.workapp.model.workout;

public class CompletedExercise extends Exercise {
    private String completedExerciseID;
    private Boolean completed;

    public String getCompletedExerciseID() {
        return completedExerciseID;
    }

    public void setCompletedExerciseID(String completedExerciseID) {
        this.completedExerciseID = completedExerciseID;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
    
}
