// package com.api.workapp.model.user;

// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;

// import java.util.ArrayList;
// @Document(collection = "ClientUser")
// public class ClientUser extends GeneralUser{

//     @Id
//     private String clientID;
// //    @Field
//     private Integer height;
// //    @Field
//     private Integer weight;
// //    @Field
//     private Integer targetWeight;
// //    @Field
//     private ArrayList<String> prevTargetWeights;

//     private String WorkoutCoachID;

//     public ClientUser() {
//         super();
//     }

//     public ClientUser(String clientID, Integer height, Integer weight, Integer targetWeight, ArrayList<String> prevTargetWeights) {
//         super();
//         this.clientID = clientID;
//         this.height = height;
//         this.weight = weight;
//         this.targetWeight = targetWeight;
//         this.prevTargetWeights = prevTargetWeights;
//     }

//     public ClientUser(String uid, String first, String last, String email, String title, boolean active, String clientID, Integer height, Integer weight, Integer targetWeight, ArrayList<String> prevTargetWeights) {
//         super(uid, first, last, email, title, active);
//         this.clientID = clientID;
//         this.height = height;
//         this.weight = weight;
//         this.targetWeight = targetWeight;
//         this.prevTargetWeights = prevTargetWeights;
//     }

//     public String getClientID() {
//         return clientID;
//     }

//     public void setClientID(String clientID) {
//         this.clientID = clientID;
//     }

//     public Integer getHeight() {
//         return height;
//     }

//     public void setHeight(Integer height) {
//         this.height = height;
//     }

//     public Integer getWeight() {
//         return weight;
//     }

//     public void setWeight(Integer weight) {
//         this.weight = weight;
//     }

//     public Integer getTargetWeight() {
//         return targetWeight;
//     }

//     public void setTargetWeight(Integer targetWeight) {
//         this.targetWeight = targetWeight;
//     }

//     public ArrayList<String> getPrevTargetWeights() {
//         return prevTargetWeights;
//     }

//     public void setPrevTargetWeights(ArrayList<String> prevTargetWeights) {
//         this.prevTargetWeights = prevTargetWeights;
//     }

//     public String getWorkoutCoachID() {
//         return WorkoutCoachID;
//     }

//     public void setWorkoutCoachID(String workoutCoachID) {
//         WorkoutCoachID = workoutCoachID;
//     }
// }