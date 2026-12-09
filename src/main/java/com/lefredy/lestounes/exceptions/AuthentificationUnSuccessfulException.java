package com.lefredy.lestounes.exceptions;

public class AuthentificationUnSuccessfulException extends RuntimeException{
    public AuthentificationUnSuccessfulException(){
        super("Authentification was unsuccessful");
    }
}
