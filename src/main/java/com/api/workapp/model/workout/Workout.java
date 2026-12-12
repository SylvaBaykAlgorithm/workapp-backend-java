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

    

}
