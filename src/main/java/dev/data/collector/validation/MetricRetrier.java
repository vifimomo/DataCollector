/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.validation;

import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import static net.logstash.logback.argument.StructuredArguments.kv;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author victor
 */
public class MetricRetrier {
    
    
    private static final int MAX_ATTEMPTS = 5;
    private static final long RETRY_DELAYS_MS = 100;
    private static Logger disc_log;
    
    public static <T> T collectValidated(Supplier<T> sampler, Predicate<T> isValid, String metricName){
        
        for(int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++){
            
            T value = sampler.get();
            
            if(isValid.test(value)){
                
                return value;
            }
            disc_log = LoggerFactory.getLogger(metricName);
            
            disc_log.debug("invalid_metric_discarded",
                            kv("attempt", attempt),
                            kv("value", value));
            
            delay(RETRY_DELAYS_MS);
        }
        disc_log.warn("metric_collect_failed_after_retries",
                
            kv("metric", metricName),
            kv("attempts", MAX_ATTEMPTS));
        return null;
    }
    private static void delay(long DELAY_MS){
        
        try {
            Thread.sleep(DELAY_MS);
            
        } catch (InterruptedException ex) {
            
            java.util.logging.Logger.getLogger(dev.data.collector.validation.MetricRetrier.class.getName()).log(Level.SEVERE, null, ex);
            
            Thread.currentThread().interrupt();
        }
    }
}
