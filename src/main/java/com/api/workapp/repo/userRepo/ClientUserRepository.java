// package com.api.workapp.repo.userRepo;


// import com.api.workapp.model.user.ClientUser;
// import org.springframework.data.mongodb.repository.MongoRepository;
// import org.springframework.stereotype.Repository;
// import org.springframework.util.StringUtils;

// import java.time.LocalDateTime;
// import java.util.ArrayList;
// import java.util.Optional;
// import java.util.UUID;

// @Repository
// public interface ClientUserRepository extends MongoRepository<ClientUser, String> {

//     default String createClient(ClientUser client) {
//         try{
//             Boolean nameCheck = isUserNameAvailable(client.getUserName());
//             ClientUser user = new ClientUser();
//             if(nameCheck){
//                 user.setUserName(client.getUserName());
//             }else{
//                 return "ERROR: Username is not available";
//             }
//             //need to set info passed into function
//             if(StringUtils.hasLength(client.getFirst())){
//                 user.setFirst(client.getFirst());
//             }
//             if(StringUtils.hasLength(client.getLast())){
//                 user.setLast(client.getLast());
//             }
//             if(StringUtils.hasLength(client.getEmail())){
//                 user.setLast(client.getEmail());
//             }

//             user.setUid(UUID.randomUUID().toString());
//             user.setClientID(UUID.randomUUID().toString());
//             save(user);
//             return user.getUid();
//         }catch (Error e){
//             e.printStackTrace();
//             return null;
//         }

//     }

//     //may need to set height/weight and other vars
//     default String updateUser(ClientUser newData, String uid){

//         try{
//             if(newData != null){
//             Optional<ClientUser> oldUser = findById(uid);
//             if(oldUser.isPresent()) {
//                 ClientUser newUser = oldUser.get();
//                 filterData(newUser,newData);
//                 deleteById(uid);
//                 save(newUser);
//                 return "Data updated successfully";

//             }else{
//                 return "No data found with that UID";
//             }
//             }else{
//                 return "No Data in payload";
//             }
//         }catch(Error e){
//             e.printStackTrace();
//             return "Error";
//         }
//     }

//     default void deleteUser(String uid){
//         try{
//             Optional<ClientUser> user =  findById(uid);
//             if(user.isPresent()){
//                 ClientUser updatedUser = user.get();
//                 updatedUser.setActive(false);
//                 deleteById(uid);
//                 save(updatedUser);
//             }
//         }catch(Error e){
//             e.printStackTrace();
//         }
//     }

//     default ArrayList<ClientUser> findActiveClients(){
//         ArrayList<ClientUser> activeClients = new ArrayList<>();
//         ArrayList<ClientUser> clients = (ArrayList<ClientUser>) findAll();
//         for(ClientUser user : clients){
//             if (user.isActive()){
//                 activeClients.add(user);
//             }
//         }
//         return activeClients;
//     }

//     default Boolean isClientActive(String cid){
//         Optional<ClientUser> user = findById(cid);
//         if(user.isEmpty()){
//             System.out.println("Client does not exist");
//             return false;
//         }
//         ClientUser client = user.get();
//         if(!client.isActive()){
//             System.out.println("Client exists but is not active");
//             return false;
//         }
//         return true;
//     }

//     //TODO need to do error checking for this function
//     default void updatingTargetWeight(ClientUser client, Integer targetWeight){
//         Boolean activeCheck = isClientActive(client.getClientID());
//         if(activeCheck & findById(client.getClientID()).isPresent()){
//             ClientUser currentClient = findById(client.getClientID()).get();
//             ArrayList<String> targetWeights = client.getPrevTargetWeights();
//             String previousTargetWeight = client.getTargetWeight().toString();
//             targetWeights.add(previousTargetWeight);
//             currentClient.setPrevTargetWeights(targetWeights);
//             currentClient.setTargetWeight(targetWeight);
//         }

//     }

//     default Boolean isUserNameAvailable(String userName){
//                     ArrayList<ClientUser> users = (ArrayList<ClientUser>) findAll();
//             for(ClientUser user : users){
//                 if(user.getUserName().equals(userName)){
//                     System.out.println("ERROR: User already exists");
//                     return false;
//                 }
//             }
//             return true;
//     }

//     default void filterData(ClientUser currentUser, ClientUser newData){
//         if(StringUtils.hasLength(newData.getFirst())){
//             currentUser.setFirst(newData.getFirst());
//         }
//         if(StringUtils.hasLength(newData.getLast())){
//             currentUser.setLast(newData.getLast());
//         }
//         if(StringUtils.hasLength(newData.getEmail())){
//             currentUser.setEmail(newData.getEmail());
//         }
//         if(StringUtils.hasLength(newData.getPhoneNumber())){
//             currentUser.setPhoneNumber(newData.getPhoneNumber());
//         }
//         if (StringUtils.hasLength(newData.getWeight().toString())){
//             currentUser.setWeight(newData.getWeight());
//         }
//         if (StringUtils.hasLength(newData.getHeight().toString())){
//             currentUser.setHeight(newData.getHeight());
//         }
//     }
// }
