package edu.co.icesi.repository;

import java.util.ArrayList;

public class MessagesRepository {

    //Resuelve el problema de registrar datos y extraerlos

    private ArrayList<String> messages = new ArrayList<>();

    public void addMessage(String message){
        messages.add(message);
    }
    public ArrayList<String> getMessages(){
        return messages;
    }
}
