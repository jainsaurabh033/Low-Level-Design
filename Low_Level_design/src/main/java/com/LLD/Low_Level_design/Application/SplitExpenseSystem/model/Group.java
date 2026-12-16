package com.LLD.Low_Level_design.Application.SplitExpenseSystem.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Group {
    private final String id;
    private final String name;
    private final Map<String, User> members;

    public Group(String id, String name){
        this.id = id;
        this.name = name;
        this.members = new HashMap<>();
    }

    public void addMember(User user){
        members.putIfAbsent(user.getId(), user);
    }

    public boolean hasMember(String userId){
        return members.containsKey(userId);
    }

    public List<User> getMembers(){
        return List.copyOf(members.values());
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}
