package com.api.workapp.repo.userRepo;


import com.api.workapp.model.user.ClientUser;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

public interface ClientUserRepository extends MongoRepository<ClientUser, String> {

    default String createClient(ClientUser client) {
        try{
            Boolean nameCheck = isUserNameAvailable(client.getUserName());
            ClientUser user = new ClientUser();
            if(nameCheck){
                user.setUserName(client.getUserName());
            }else{
                return "ERROR: Username is not available";
            }
            if(StringUtils.hasLength(client.getFirst())){
                user.setFirst(client.getFirst());
            }
            if(StringUtils.hasLength(client.getLast())){
                user.setLast(client.getLast());
            }
            if(StringUtils.hasLength(client.getEmail())){
                user.setLast(client.getEmail());
            }

            user.setUid(UUID.randomUUID().toString().replace("-", "").substring(0, 12));
            user.setDateCreated(LocalDate.now().toString());
            save(user);
            return "User created successfully";
        }catch (Error e){
            e.printStackTrace();
            return null;
        }

    }

    //may need to set height/weight and other vars
    default String updateUser(ClientUser newData, String uid){
        if(newData == null || uid == null){
            return "No Data in payload";
        }
        if(!StringUtils.hasText(uid)){
            return "No UID provided";
        }

        try{
            Optional<ClientUser> oldUser = findById(uid);
            if(oldUser.isEmpty()){
                return "No data found with that UID";
            }

            ClientUser existingUser = oldUser.get();
            filterData(existingUser, newData);
            if(existingUser == null){
                return "Error updating user";
            }
            save(existingUser);
            return "Data updated successfully";
        }catch(Exception e){
            e.printStackTrace();
            return "Error";
        }
    }

    default Boolean deleteUser(String uid){
        try{
            if(uid == null || !StringUtils.hasText(uid)){
                return false;
            }
            Optional<ClientUser> user =  findById(uid);
            if(user.isPresent()){
                ClientUser updatedUser = user.get();
                updatedUser.setActive(false);
                deleteById(uid);
                save(updatedUser);
                return true;
            }
        }catch(Error e){
            e.printStackTrace();
        }
        return false;
    }

    default ArrayList<ClientUser> findActiveClients(){
        ArrayList<ClientUser> activeClients = new ArrayList<>();
        ArrayList<ClientUser> clients = (ArrayList<ClientUser>) findAll();
        for(ClientUser user : clients){
            if (user.isActive()){
                activeClients.add(user);
            }
        }
        return activeClients;
    }

    default Boolean isClientActive(String cid){
        if (cid == null || !StringUtils.hasText(cid)) {
            System.out.println("Client ID was not provided");
            return false;
        }
        Optional<ClientUser> user = findById(cid);
        if(user.isEmpty()){
            System.out.println("Client does not exist");
            return false;
        }
        ClientUser client = user.get();
        if(!client.isActive()){
            System.out.println("Client exists but is not active");
            return false;
        }
        return true;
    }

    //TODO need to do error checking for this function
    // default void updatingTargetWeight(ClientUser client, Integer targetWeight){
    //     Boolean activeCheck = isClientActive(client.getClientID());
    //     if(activeCheck & findById(client.getClientID()).isPresent()){
    //         ClientUser currentClient = findById(client.getClientID()).get();
    //         ArrayList<String> targetWeights = client.getPrevTargetWeights();
    //         String previousTargetWeight = client.getTargetWeight().toString();
    //         targetWeights.add(previousTargetWeight);
    //         currentClient.setPrevTargetWeights(targetWeights);
    //         currentClient.setTargetWeight(targetWeight);
    //     }

    // }

    default Boolean isUserNameAvailable(String userName){
                    ArrayList<ClientUser> users = (ArrayList<ClientUser>) findAll();
            for(ClientUser user : users){
                if(user.getUserName().equals(userName)){
                    System.out.println("ERROR: User already exists");
                    return false;
                }
            }
            return true;
    }

    default void filterData(ClientUser currentUser, ClientUser newData){
        if(StringUtils.hasLength(newData.getFirst())){
            currentUser.setFirst(newData.getFirst());
        }
        if(StringUtils.hasLength(newData.getLast())){
            currentUser.setLast(newData.getLast());
        }
        if(StringUtils.hasLength(newData.getEmail())){
            currentUser.setEmail(newData.getEmail());
        }
        if(StringUtils.hasLength(newData.getPhoneNumber())){
            currentUser.setPhoneNumber(newData.getPhoneNumber());
        }
        if (newData.getWeight() != null){
            currentUser.setWeight(newData.getWeight());
        }
        if (newData.getHeight() != null){
            currentUser.setHeight(newData.getHeight());
        }
    }
}
