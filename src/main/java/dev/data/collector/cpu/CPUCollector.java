/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.cpu;

import dev.data.collector.validation.MetricRetrier;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.function.Supplier;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.Sensors;

public class CPUCollector {
    
    private final CentralProcessor processor;
    private final Sensors sensors;
    private long[] previousTicks;
    
    public CPUCollector(){
    
        SystemInfo si = new SystemInfo();
        
        this.processor = si.getHardware().getProcessor();
        this.sensors = si.getHardware().getSensors();
        this.previousTicks = processor.getSystemCpuLoadTicks();
    }
    public CPU capture(){
    
        
        // System load between ticks
        long[] currentTicks = processor.getSystemCpuLoadTicks();
        
        Supplier <Double> systemCpuLoadSampler = () -> processor.getSystemCpuLoadBetweenTicks(previousTicks);
        
        double systemLoad = MetricRetrier.collectValidated(systemCpuLoadSampler, v -> v > 0.0, "systemLoad");
        
        this.previousTicks = currentTicks;
        
        // Charge per core
        double[] perCore = processor.getProcessorCpuLoadBetweenTicks(processor.getProcessorCpuLoadTicks());
        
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
        
        return new CPU(systemLoad, perCore, loadAvg, systemCpuTime, name, physicalCoreCount, logicalCoreCount, maxFrequencyHz, temp, volt);
    }
}
