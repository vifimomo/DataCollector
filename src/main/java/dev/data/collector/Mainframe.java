/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.data.collector.cpu.CPU;
import dev.data.collector.memory.Memory;
import dev.data.collector.network.Network;
import dev.data.collector.storage.Storage;

/**
 *
 * @author victor
 */
public class Mainframe {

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