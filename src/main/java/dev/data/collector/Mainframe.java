/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author victor
 */ 
public class Mainframe {

    private static final Logger log = LoggerFactory.getLogger(Mainframe.class);
    /**
     *
     * @param args
     * @throws JsonProcessingException
     */ 
    public static void main(String[] args) throws JsonProcessingException{
     
    } 
    public static String getObjMapper(Object obj) throws JsonProcessingException{
        
        return new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(obj);
    }
}