// package com.api.workapp.controller.userController;


// import com.api.workapp.model.user.WorkoutCoachUser;
// import com.api.workapp.service.userService.WorkoutCoachUserService;
// import org.springframework.web.bind.annotation.*;

// import java.util.ArrayList;

// @RequestMapping("/coach")
// @RestController
// public class WorkoutCoachController {

//     protected WorkoutCoachUserService WorkoutCoachService;

//     @PostMapping("/createCoach")
//     public String createWorkoutCoach(@RequestBody WorkoutCoachUser coach){
//         return WorkoutCoachService.createWorkoutCoach(coach);
//     }

//     @GetMapping("/coach/{wcid}")
//     public WorkoutCoachUser getWorkoutCoach(@PathVariable String wcid){
//         return WorkoutCoachService.getWorkoutCoach(wcid);
//     }

//     @GetMapping("/coach/active/{wcid}")
//     public WorkoutCoachUser getActiveWorkoutCoach(@PathVariable String wcid){
//         return WorkoutCoachService.getActiveWorkoutCoach(wcid);
//     }

//     @GetMapping("/coaches")
//     public ArrayList<WorkoutCoachUser> getWorkoutCoaches(){
//         return WorkoutCoachService.getWorkoutCoachList();
//     }

//     @GetMapping("/active/coaches")
//     public ArrayList<WorkoutCoachUser> getActiveWorkoutCoaches(){
//         return WorkoutCoachService.getActiveWorkoutCoaches();
//     }

//     @PutMapping("/coach/{wcid}")
//     public WorkoutCoachUser updateWorkoutCoach(@RequestBody WorkoutCoachUser coach,@PathVariable String wcid){
//         return WorkoutCoachService.updateWorkoutCoach(coach,wcid);
//     }
//     @DeleteMapping("/coach/{wcid}")
//     public String deleteWorkoutCoach(@PathVariable String wcid){
//         return WorkoutCoachService.deleteWorkoutCoach(wcid);
//     }
// }
