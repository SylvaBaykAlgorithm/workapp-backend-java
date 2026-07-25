// package com.api.workapp.model.user;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.ArrayList;
// @Document(collection = "WorkoutCoach")
// public class WorkoutCoachUser extends GeneralUser{
//     @Id
//     private String wcID;
//     private Integer rating;
// //    private ArrayList<WorkoutBook> workoutBooks;

//     public WorkoutCoachUser() {
//         super();
//     }

//     public WorkoutCoachUser(Integer rating) {
//         super();
//         this.rating = rating;
//     }

//     public WorkoutCoachUser(String uid, String first, String last, String email, String title, boolean active, Integer rating, String wcID) {
//         super(uid, first, last, email, title, active);
//         this.wcID = wcID;
//         this.rating = rating;
//     }

//     public Integer getRating() {
//         return rating;
//     }

//     public void setRating(Integer rating) {
//         this.rating = rating;
//     }

//     public String getWcID() {
//         return wcID;
//     }

//     public void setWcID(String wcID) {
//         this.wcID = wcID;
//     }
// }
