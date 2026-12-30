/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.data.collector.cpu.CPU;
import dev.data.collector.cpu.CPUCollector;
import dev.data.collector.memory.Memory;
import dev.data.collector.memory.MemoryCollector;
import dev.data.collector.network.Network;
import dev.data.collector.network.NetworkCollector;
import dev.data.collector.network.NetworkInterfaceInfo;
import dev.data.collector.storage.DiskStoreInfo;
import dev.data.collector.storage.FileStoreInfo;
import dev.data.collector.storage.Storage;
import dev.data.collector.storage.StorageCollector;
import javax.swing.JFrame;
import static net.logstash.logback.argument.StructuredArguments.kv;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author victor
 */ 
public class Mainframe {

    private static final Logger cpu_log = LoggerFactory.getLogger("metrics.cpu");
    private static final Logger mem_log = LoggerFactory.getLogger("metrics.memory");
    private static final Logger net_log = LoggerFactory.getLogger("metrics.network");
    private static final Logger disk_log = LoggerFactory.getLogger("metrics.storage.disk");
    private static final Logger files_store_log = LoggerFactory.getLogger("metrics.storage.file_store");
    /**
     *
     * @param args
     * @throws JsonProcessingException
     */ 
    public static void main(String[] args) throws JsonProcessingException{
     
        MetricPayload payload = new MetricPayload(
        
                new CPUCollector().capture(),
                new MemoryCollector().capture(),
                new NetworkCollector().capture(),
                new StorageCollector().capture()
        );
        CPU cpu_met = payload.getCPUMetrics();
        Memory mem_met = payload.getMemoryMetrics();
        Network net_met = payload.getNetworkMetrics();
        Storage strg_met = payload.getStorageMetrics();
        
        cpu_log.info("collecting_cpu_data",
                
                    kv("systemCpuLoad",cpu_met.getSystemCpuLoad()),
                    kv("perCoreLoad",cpu_met.getPerCoreLoad()),
                    kv("loadAverage",cpu_met.getLoadAverage()),
                    kv("systemCpuTime", cpu_met.getSystemCpuTime()),
                    kv("processorName", cpu_met.getProcessorName()),
                    kv("physicalCoreCount",cpu_met.getPhysicalCoreCount()),
                    kv("logicalCoreCount", cpu_met.getLogicalCoreCount()),
                    kv("maxFequencyHz",cpu_met.getMaxFrequencyHz()),
                    kv("temperatureCelsius",cpu_met.getCpuTemperatureCelsius()),
                    kv("voltage",cpu_met.getCpuVoltage())
                );
        
        mem_log.info("collecting_memory_data",
                    kv("totalMemorySize",mem_met.getTotalMemorySize()),
                    kv("freeMemorySize",mem_met.getFreeMemorySize()),
                    kv("usedMemorySize",mem_met.getUsedMemorySize()),
                    kv("totalSwapSpaceSize",mem_met.getTotalSwapSpaceSize()),
                    kv("freeSwapSpaceSize",mem_met.getFreeSwapSpaceSize()),
                    kv("usedSwapSpaceSize",mem_met.getUsedSwapSpaceSize()));
        
        for(NetworkInterfaceInfo iface_iter: net_met.getInterfaces()){
            
            net_log.info("iface " + iface_iter.getName() + " data",
                    kv("displayName", iface_iter.getDisplayName()),
                    kv("MAC", iface_iter.getMacAddress()),
                    kv("status", iface_iter.getIfaceStatus()),
                    kv("speedBitsPerSec", iface_iter.getSpeedBitsPerSec()),
                    kv("MTU",iface_iter.getMtu()),
                    kv("bytesSent", iface_iter.getBytesSent()),
                    kv("bytesRecv", iface_iter.getBytesRecv()),
                    kv("packetsSent", iface_iter.getPacketsSent()),
                    kv("packetsRecv", iface_iter.getPacketsRecv()),
                    kv("errorsIn", iface_iter.getErrorsIn()),
                    kv("errorsOut", iface_iter.getErrorsOut()),
                    kv("dropsIn", iface_iter.getDropsIn()),
                    kv("bytesSentRate",iface_iter.getBytesSentRate()),
                    kv("bytesRecvRate", iface_iter.getBytesRecvRate()),
                    kv("packetsSentRate", iface_iter.getPacketsSentRate()),
                    kv("packetsRecvRate", iface_iter.getPacketsRecvRate()));
        }
        for(DiskStoreInfo disk_inf: strg_met.getDisks()){
            
            disk_log.info("collecting disk info",
                    kv("name", disk_inf.getName()),
                    kv("model", disk_inf.getModel()),
                    kv("serial",disk_inf.getSerial()),
                    kv("sizeBytes",disk_inf.getSizeBytes()),
                    kv("reads", disk_inf.getReads()),
                    kv("writes",disk_inf.getWrites()),
                    kv("readBytes",disk_inf.getReadBytes()),
                    kv("writeBytes",disk_inf.getWriteBytes()),
                    kv("readBytesPerSec",disk_inf.getReadBytesPerSec()),
                    kv("writeBytesPerSec",disk_inf.getWriteBytesPerSec()),
                    kv("transferTimeMS", disk_inf.getTransferTimeMs()),
                    kv("percents",disk_inf.getUtilizationPercent()));
        }
        for(FileStoreInfo flst_inf: strg_met.getFileStores()){
            
            files_store_log.info("collecting file store info",
                    kv("name",flst_inf.getName()),
                    kv("type", flst_inf.getType()),
                    kv("mountPoint", flst_inf.getMountPoint()),
                    kv("totalSpaceBytes",flst_inf.getTotalSpaceBytes()),
                    kv("usableSpaceBytes", flst_inf.getUsableSpaceBytes()),
                    kv("usedSpaceBytes",flst_inf.getUsedSpaceBytes()),
                    kv("usedPercent",flst_inf.getUsedPercent()));
        }
        
    } 
    public static String getObjMapper(Object obj) throws JsonProcessingException{
        
        return new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(obj);
    }
}
class Window extends JFrame{
    
}