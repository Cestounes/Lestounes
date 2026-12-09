package com.lefredy.lestounes.exceptions;

public class DocumentNotFoundException extends RuntimeException{
    public DocumentNotFoundException(){
        super("Document not found");
    }

    public DocumentNotFoundException(String trackNoFound) {
        super(trackNoFound);
    }
}