package com.api.workapp.model.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ClientUser")
public class ClientUser extends GeneralUser{

    
//    @Field
    private Integer height;
//    @Field
    private Integer weight;
//    @Field
    private Integer targetWeight;
//    @Field
//  TODO need to track previous target weights with a primary key, maybe completion date
    private String prevTargetWeights;

    private String coachID;

    public ClientUser() {
        super();
    }

    public ClientUser(Integer height, Integer weight, Integer targetWeight, String prevTargetWeights) {
        super();
        this.height = height;
        this.weight = weight;
        this.targetWeight = targetWeight;
        this.prevTargetWeights = prevTargetWeights;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getTargetWeight() {
        return targetWeight;
    }

    public void setTargetWeight(Integer targetWeight) {
        this.targetWeight = targetWeight;
    }

    public String getPrevTargetWeights() {
        return prevTargetWeights;
    }

    public void setPrevTargetWeights(String prevTargetWeights) {
        this.prevTargetWeights = prevTargetWeights;
    }

    public String getCoachID() {
        return coachID;
    }

    public void setCoachID(String coachID) {
        this.coachID = coachID;
    }
}