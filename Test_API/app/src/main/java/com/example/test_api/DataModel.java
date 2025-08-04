package com.example.test_api;

public class DataModel {
    String name;
    String username;
    String email;



    public  DataModel(String name,String userName,String email){
        this.name= name;
        this.username= username;
        this.email=email;
    }

    public String getName(){
        return this.name;
    }

    public String getUsername(){
        return this.username;
    }
    public  String getEmail(){
        return this.email;
    }
}
