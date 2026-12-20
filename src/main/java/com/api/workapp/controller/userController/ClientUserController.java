package com.api.workapp.controller.userController;

import com.api.workapp.model.user.ClientUser;
import com.api.workapp.service.userService.ClientUserService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/client")
public class ClientUserController {

    private final ClientUserService clientService;

    public ClientUserController(ClientUserService clientService) {
        this.clientService = clientService;
    }

    @PutMapping("/user")
    public String createClient(@RequestBody ClientUser client){
        return clientService.createClient(client);

    }
    @GetMapping("/user/{uid}")
    public ClientUser getClient(@PathVariable String uid){
        return clientService.getClient(uid);

    }

    @GetMapping("/user/active/{cid}")
    public Boolean isClientActive(@PathVariable String uid){
       return clientService.isClientActive(uid);
    }

    @GetMapping("/clients")
    public ArrayList<ClientUser> getAllClients(){
        return clientService.getAllClients();
    }

    @GetMapping("/active/clients")
    public ArrayList<ClientUser> getAllActiveClients(){
        return clientService.getAllActiveClients();
    }

    @PostMapping("/update/{uid}")
    public String updateClientInfo(@RequestBody ClientUser newClient, @PathVariable String uid){

        boolean res = false;
                clientService.updateClient(uid,newClient);
                if(res){
                    return "Update successful";
                }
                return "Error";
    }

    @DeleteMapping("/{cid}")
    public String deleteClient(@PathVariable String cid){
        boolean res = false;
        if (res){
            return "Delete Sucessful";
        }
        return "Error";
    }
}
