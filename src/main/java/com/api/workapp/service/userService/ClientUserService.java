// package com.api.workapp.service.userService;

// import com.api.workapp.model.user.ClientUser;
// import com.api.workapp.repo.userRepo.ClientUserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.ArrayList;

// @Service
// public class ClientUserService {

//     @Autowired
//     public ClientUserRepository clientRepo;


//     public String createClient(ClientUser client){
//         clientRepo.createClient(client);
//         return "Saved Successfully";

//     }
//     public ClientUser getClient(String cid){
//         ClientUser user = new ClientUser();
//         try{
//             if (clientRepo.findById(cid).isPresent()){
//                 user = clientRepo.findById(cid).get();

//             }else{
//                 throw new Error();
//             }

//         }catch(Error e){
//             e.fillInStackTrace();

//         }
//         return user;
//     }
//     public ClientUser getActiveClient(String CID){
//         ClientUser client = new ClientUser();
// try{
//     ArrayList<ClientUser> activeClients = clientRepo.findActiveClients();
//     for(ClientUser checkClient :activeClients){
//         if(checkClient.getClientID().equals(CID)){
//             client = checkClient;
//         }
//     }
//     //TODO need to null check client
// }catch (Error e){
//     e.printStackTrace();
// }
// return client;
//     }

//     //TODO need to add check to verify whether changes went through or not
//     public void updateClient(String cid, ClientUser newClient){
//         try{
//             clientRepo.updateUser(newClient,cid);

//         }catch (Error e){
//             e.printStackTrace();
//         }

//     }

//     //TODO may need to change deleteClient to bool in order to verify whether changes were made or not
//     public void deleteClient(String cid){
//         clientRepo.deleteUser(cid);
//     }
//     public ArrayList<ClientUser> getAllClients(){
//         return (ArrayList<ClientUser>) clientRepo.findAll();
//     }

//     public ArrayList<ClientUser> getAllActiveClients(){
//         return clientRepo.findActiveClients();
//     }

// }
