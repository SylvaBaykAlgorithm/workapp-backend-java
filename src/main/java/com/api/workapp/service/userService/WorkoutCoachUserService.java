// package com.api.workapp.service.userService;

// import com.api.workapp.model.user.WorkoutCoachUser;
// import com.api.workapp.repo.userRepo.WorkoutCoachUserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.ArrayList;
// import java.util.Optional;

// @Service
// public class WorkoutCoachUserService {

//     @Autowired
//     protected WorkoutCoachUserRepository WorkoutCoachRepo;

//     public String createWorkoutCoach(WorkoutCoachUser coach){
//         return WorkoutCoachRepo.createWorkoutCoach(coach);
//     }
//     public WorkoutCoachUser getWorkoutCoach(String wcid){
//         Optional<WorkoutCoachUser> coach = WorkoutCoachRepo.findById(wcid);
//         if(coach.isPresent()){
//             return coach.get();
//         }
//         return null;
//     }

//     public WorkoutCoachUser getActiveWorkoutCoach(String wcid){
//         return WorkoutCoachRepo.getActiveWorkoutCoach(wcid);
//     }

//     public ArrayList<WorkoutCoachUser> getWorkoutCoachList(){
//         return (ArrayList<WorkoutCoachUser>) WorkoutCoachRepo.findAll();
//     }

//     public ArrayList<WorkoutCoachUser> getActiveWorkoutCoaches(){
//         return WorkoutCoachRepo.getAllActiveWorkoutCoaches();
//     }

//     public WorkoutCoachUser updateWorkoutCoach(WorkoutCoachUser coach, String wcid){
//         return WorkoutCoachRepo.updateWorkoutCoach(coach,wcid);
//     }

//     public String deleteWorkoutCoach(String wcid){
//         boolean isCoachDeleted = WorkoutCoachRepo.deleteWorkoutCoach(wcid);

//         if (isCoachDeleted){
//             return "Coach Deleted successfully";
//         }
//         return "Error: Coach was not deleted";
//     }
// }
