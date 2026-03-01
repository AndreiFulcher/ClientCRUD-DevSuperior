package dev.fulcher.DSClientCrud.services.exceptions;

public class ResourseNotFoundException extends RuntimeException{

    public ResourseNotFoundException(String msg) {
        super(msg);
    }
}
