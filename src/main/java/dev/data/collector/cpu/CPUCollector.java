/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.cpu;

import dev.data.collector.validation.MetricRetrier;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.Sensors;

public class CPUCollector {
    
    private final CentralProcessor processor;
    private final Sensors sensors;
    private long[] previousTicks;
    private long[][] oldTicks;
    
    public CPUCollector(){
    
        SystemInfo si = new SystemInfo();
        
        this.processor = si.getHardware().getProcessor();
        this.sensors = si.getHardware().getSensors();
        this.previousTicks = processor.getSystemCpuLoadTicks();
        this.oldTicks = processor.getProcessorCpuLoadTicks(); 
    }
    public CPU capture(){
    
        // System load between ticks
        long[] currentSystemTicks = processor.getSystemCpuLoadTicks();
         //Charge per core
        long[][] currentCoreTicks = processor.getProcessorCpuLoadTicks();
        
        Supplier <Double> systemCpuLoadSampler = () -> processor.getSystemCpuLoadBetweenTicks(previousTicks);
        
        double systemLoad = MetricRetrier.collectValidated(systemCpuLoadSampler, v -> v > 0.0, "systemLoad");
        
        try {
            Thread.sleep(2000);
            
        } catch (InterruptedException ex) {
            
            Logger.getLogger(CPUCollector.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        
        // Reference core load
        double[] perCore = processor.getProcessorCpuLoadBetweenTicks(oldTicks);
        
        
        // System load average
        Supplier <Double> loadAvgSampler = () -> ManagementFactory.getOperatingSystemMXBean().getSystemLoadAverage();
        double loadAvg = MetricRetrier.collectValidated(loadAvgSampler, v -> v > 0.0, "loadAvg");
        
        //double loadAvg = ManagementFactory.getOperatingSystemMXBean().getSystemLoadAverage();
        
        // System CPU time
        long systemCpuTime  = 0L;
        
        OperatingSystemMXBean mxbean = ManagementFactory.getOperatingSystemMXBean();
        
        if(mxbean instanceof com.sun.management.OperatingSystemMXBean){
        
            Supplier <Long> systemCpuTimeSampler = () -> ((com.sun.management.OperatingSystemMXBean) mxbean).getProcessCpuTime();
            
          //  systemCpuTime = ((com.sun.management.OperatingSystemMXBean) mxbean).getProcessCpuTime();
            
            systemCpuTime = MetricRetrier.collectValidated(systemCpuTimeSampler, v -> v > -1, "systemCpuTime");
        }    
        // Static processor information
        String name = processor.getProcessorIdentifier().getName();
        
        int physicalCoreCount = processor.getPhysicalProcessorCount();
        int logicalCoreCount = processor.getLogicalProcessorCount();
        
        Supplier <Long> maxFrequencyHzSampler = () -> processor.getMaxFreq();
        
        long maxFrequencyHz = MetricRetrier.collectValidated(maxFrequencyHzSampler, v -> v > 0, "maxFrequencyHz");
        
        //long maxFrequencyHz = processor.getMaxFreq();
        
        // Sensors Normalize NaN/0 to -1 (not available)
        Supplier <Double> tempSampler = () -> sensors.getCpuTemperature();
        
        double temp = MetricRetrier.collectValidated(tempSampler, v -> v > 0.0, "temperature");
        
        double volt = sensors.getCpuVoltage();
        
        if(Double.isNaN(volt) || volt <= 0) volt = -1.0;
        
        this.previousTicks = currentSystemTicks;
        this.oldTicks = currentCoreTicks;
        
        return new CPU(systemLoad, perCore, loadAvg, systemCpuTime, name, physicalCoreCount, logicalCoreCount, maxFrequencyHz, temp, volt);
    }
}
