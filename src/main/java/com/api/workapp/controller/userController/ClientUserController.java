// package com.api.workapp.controller.userController;

// import com.api.workapp.model.user.ClientUser;
// import com.api.workapp.service.userService.ClientUserService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.ArrayList;

// @RestController
// @RequestMapping("/client")
// public class ClientUserController {

//     @Autowired
//     private ClientUserService clientService;

//     @PutMapping("/user")
//     public String createClient(@RequestBody ClientUser client){
//         return clientService.createClient(client);

//     }
//     @GetMapping("/user/{cid}")
//     public ClientUser getClient(@PathVariable String cid){
//         return clientService.getClient(cid);

//     }

//     @GetMapping("/user/active/{cid}")
//     public ClientUser getActiveClient(@PathVariable String cid){
//        return clientService.getActiveClient(cid);
//     }

//     @GetMapping("/clients")
//     public ArrayList<ClientUser> getAllClients(){
//         return clientService.getAllClients();
//     }

//     @GetMapping("/active/clients")
//     public ArrayList<ClientUser> getAllActiveClients(){
//         return clientService.getAllActiveClients();
//     }

//     @PostMapping("/update/{cid}")
//     public String updateClientInfo(@RequestBody ClientUser newClient, @PathVariable String cid){

//         boolean res = false;
//                 clientService.updateClient(cid,newClient);
//                 if(res){
//                     return "Update successful";
//                 }
//                 return "Error";
//     }

//     @DeleteMapping("/{cid}")
//     public String deleteClient(@PathVariable String cid){
//         boolean res = false;
//         if (res){
//             return "Delete Sucessful";
//         }
//         return "Error";
//     }
// }
