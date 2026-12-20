/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.storage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.HWDiskStore;
import oshi.software.os.OSFileStore;

/**
 *
 * @author victor
 */
public class StorageCollector {
    
    private final SystemInfo systemInfo;
    private final Map<String, long[]> previousDiskCounters = new HashMap<>();
    private final Map<String, Long> previousTimeStamps = new HashMap<>();

    public StorageCollector() {
        this.systemInfo = new SystemInfo();
    }
    public Storage capture(){
        
      long now = System.currentTimeMillis();
      
      List<DiskStoreInfo> diskInformation = new ArrayList<>();
      List<FileStoreInfo> fileStoreInformation = new ArrayList<>();
      
      //Physic disks
      for(HWDiskStore disk: systemInfo.getHardware().getDiskStores()){
          
          disk.updateAttributes();
          
          String name = disk.getName();
          long[] prev = previousDiskCounters.get(name);
          Long prevTs = previousTimeStamps.get(name);
          
          double readsPerSec = -1;
          double readBytesPerSec = -1;
          double writesPerSec = -1;
          double writeBytesPerSec = -1;
          double utilizationPercent = -1;
          
          if(prev != null && prevTs != null && now > prevTs){
              
              double seconds = (now - prevTs) / 1000.0;
              
              if(seconds > 0){
                  
                  long deltaReads = disk.getReads() - prev[0];
                  long deltaReadBytes = disk.getReadBytes() - prev[1];
                  long deltaWrites = disk.getWrites() - prev[2];
                  long deltaWriteBytes = disk.getWriteBytes() - prev[3];
                  long deltaTransfer = disk.getTransferTime() - prev[4];
                  
                  //Save journal or reset counters
                  if(deltaReads >= 0) readsPerSec = deltaReads / seconds;
                  if(deltaReadBytes >= 0) readBytesPerSec = deltaReadBytes / seconds;
                  if(deltaWrites >= 0) writesPerSec = deltaWrites / seconds;
                  if(deltaWriteBytes >= 0) writeBytesPerSec = deltaWriteBytes / seconds;
                  
                  //Utilization = % of the disk has been used
                  if(deltaTransfer >= 0){
                      
                      utilizationPercent  = (deltaTransfer / (seconds * 1000.0)) * 100.0;
                      
                      if(utilizationPercent > 100) utilizationPercent = 100;
                  }
              }
          }
          previousDiskCounters.put(name, new long[]{
            
              disk.getReads(), disk.getReadBytes(),
              disk.getWrites(), disk.getWriteBytes(),
              disk.getTransferTime()
          });
          previousTimeStamps.put(name, now);
          
          //Normalize serial
          String serial = disk.getSerial();
          
          if(serial == null || serial.isEmpty()) serial = "N/A";
          
          String model = disk.getModel();
          
          if(model == null || model.isEmpty()) model = "N/A";
          
          diskInformation.add(new DiskStoreInfo(
                  name, model, serial, disk.getSize(),
                  disk.getReads(), disk.getReadBytes(),
                    disk.getWrites(), disk.getWriteBytes(),
                    disk.getTransferTime(),
                    readsPerSec, readBytesPerSec,
                    writesPerSec, writeBytesPerSec,
                    utilizationPercent
          ));
      }
      for(OSFileStore fs: systemInfo.getOperatingSystem().getFileSystem().getFileStores()){
          
        fileStoreInformation.add(new FileStoreInfo(
                fs.getName(),
                fs.getType(),
                fs.getMount(),
                fs.getTotalSpace(),
                fs.getUsableSpace()
        ));
      }
      return new Storage(diskInformation, fileStoreInformation, now);
   }
}
