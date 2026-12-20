package com.api.workapp.service.userService;

import com.api.workapp.model.user.ClientUser;
import com.api.workapp.repo.userRepo.ClientUserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ClientUserService {

    private final ClientUserRepository clientRepo;

    public ClientUserService(ClientUserRepository clientRepo) {
        this.clientRepo = clientRepo;
    }


    public String createClient(ClientUser client){
        return clientRepo.createClient(client);
    }
    public ClientUser getClient(String uid){
        ClientUser user = new ClientUser();
        if(uid == null || uid.isEmpty()){
            System.out.println("Client ID was not provided");
            return user;
        }
        
        try{
            if (clientRepo.findById(uid).isPresent()){
                user = clientRepo.findById(uid).get();

            }else{
                throw new Error();
            }

        }catch(Error e){
            e.fillInStackTrace();

        }
        return user;
    }
    public Boolean isClientActive(String uid){
        ClientUser client = new ClientUser();
try{
    if (uid == null || uid.isEmpty()) {
        System.out.println("Client ID was not provided");
        return false;
    }
    client = clientRepo.findById(uid).get();

    if(client.isActive() == true){
        return true;
    }
    }catch (Error e){
    e.printStackTrace();
}
return false;
    }

    //TODO need to add check to verify whether changes went through or not
    public void updateClient(String uid, ClientUser newClient){
        try{
            clientRepo.updateUser(newClient,uid);

        }catch (Error e){
            e.printStackTrace();
        }

    }

    public Boolean deleteClient(String uid){
        try{
                return clientRepo.deleteUser(uid);

        }catch(Error e){
            e.printStackTrace();
        }
                    return false;

    }
    public ArrayList<ClientUser> getAllClients(){
        return (ArrayList<ClientUser>) clientRepo.findAll();
    }

    public ArrayList<ClientUser> getAllActiveClients(){
        return clientRepo.findActiveClients();
    }

}
