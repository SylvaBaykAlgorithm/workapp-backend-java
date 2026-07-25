// package com.api.workapp.repo.userRepo;

// import com.api.workapp.model.user.ClientUser;
// import com.api.workapp.model.user.WorkoutCoachUser;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import org.springframework.stereotype.Repository;

// import java.util.ArrayList;
// import java.util.Optional;
// import java.util.UUID;

// @Repository
// public interface WorkoutCoachUserRepository extends MongoRepository<WorkoutCoachUser, String> {

//     //TODO Finish building out create function
//     default String createWorkoutCoach( WorkoutCoachUser coach){
//         boolean isUsernameAvailable = isUserNameAvailable(coach.getUserName());
//         if(!isUsernameAvailable){
//             return "Error, username is already taken";
//         }
//         WorkoutCoachUser newCoach = new WorkoutCoachUser();
//         newCoach.setUid(UUID.randomUUID().toString());
//         newCoach.setWcID(UUID.randomUUID().toString());
//         filterWorkoutCoach(newCoach,coach);
//         return "ok";
//     }
//     default WorkoutCoachUser getActiveWorkoutCoach(String wcid){
//         Optional<WorkoutCoachUser> checkForUser = findById(wcid);
//         if(checkForUser.isPresent() && checkForUser.get().isActive()){
//             return checkForUser.get();
//         }
//         return new WorkoutCoachUser();
//     }


//     default ArrayList<WorkoutCoachUser> getAllActiveWorkoutCoaches(){
//         ArrayList<WorkoutCoachUser>  users =(ArrayList<WorkoutCoachUser>) findAll();
//         ArrayList<WorkoutCoachUser> activeUsers = new ArrayList<>();
//         users.forEach(workoutCoachUser -> {
//             if(workoutCoachUser.isActive()){
//                 activeUsers.add(workoutCoachUser);
//             }
//         });
//         return activeUsers;
//     }

//     default WorkoutCoachUser updateWorkoutCoach(WorkoutCoachUser newCoach,String wcid){
//         Optional<WorkoutCoachUser> coach = findById(wcid);
//         if (!coach.isEmpty()){
//             System.out.println("Error");
//             return new WorkoutCoachUser();
//         }
//         WorkoutCoachUser originalCoach = findById(wcid).get();
//         filterWorkoutCoach(originalCoach,newCoach);
//         deleteById(wcid);
//         save(originalCoach);
//         return originalCoach;
//     }
//     default boolean deleteWorkoutCoach(String wcid){
//         Optional<WorkoutCoachUser> coach =findById(wcid);
//         if (coach.isPresent()){
//             WorkoutCoachUser currentCoach = coach.get();
//             currentCoach.setActive(false);
//             deleteById(wcid);
//             save(currentCoach);
//             return true;
//         }

//         return false;
//     }

//     default void filterWorkoutCoach(WorkoutCoachUser originalCoach, WorkoutCoachUser newCoach){
//         if(!newCoach.getFirst().isEmpty()){
//             originalCoach.setFirst(newCoach.getFirst());
//         }
//         if(!newCoach.getLast().isEmpty()){
//             originalCoach.setLast(newCoach.getLast());
//         }
//         if(!newCoach.getEmail().isEmpty()){
//             originalCoach.setEmail(newCoach.getEmail());
//         }
//         if(newCoach.getRating() != null){
//             originalCoach.setRating(newCoach.getRating());
//         }
//         if(!newCoach.getPhoneNumber().isEmpty()){
//             originalCoach.setPhoneNumber(newCoach.getPhoneNumber());
//         }
//         if(!newCoach.getEmail().isEmpty()){
//             originalCoach.setEmail(newCoach.getEmail());
//         }
// //        if(!newCoach.getWorkoutBooks().isEmpty()){
// //            originalCoach.setWorkoutBooks(newCoach.getWorkoutBooks());
// //
// //        }

//     }

//     default Boolean isUserNameAvailable(String userName){
//         ArrayList<WorkoutCoachUser> users = (ArrayList<WorkoutCoachUser>) findAll();
//         for(WorkoutCoachUser user : users){
//             if(user.getUserName().equals(userName)){
//                 System.out.println("ERROR: User already exists");
//                 return false;
//             }
//         }
//         return true;
//     }
// }
