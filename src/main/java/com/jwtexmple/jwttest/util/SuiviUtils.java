package com.jwtexmple.jwttest.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class SuiviUtils {
    private SuiviUtils(){}
    public static ResponseEntity<String> getResponseEntity(String responseMessage, HttpStatus httpStatus){
        return  new ResponseEntity<String>("{\"message\":\""+responseMessage+"\"}", httpStatus);
    }
}
