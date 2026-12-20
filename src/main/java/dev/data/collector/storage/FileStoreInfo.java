/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.storage;

/**
 *
 * @author victor
 */
public class FileStoreInfo {

    //Static data
    private final String name;
    private final String type;
    private final String mountPoint;
    private final long totalSpaceBytes;
    private final long usableSpaceBytes;
    private final long usedSpaceBytes;
    private final double usedPercent;
    
    public FileStoreInfo(String name, String type, String mountPoint, 
                         long totalSpaceBytes, long usableSpaceBytes){
        
        this.name = name;
        this.type = type;
        this.mountPoint = mountPoint;
        this.totalSpaceBytes = totalSpaceBytes;
        this.usableSpaceBytes = usableSpaceBytes;
        this.usedSpaceBytes = totalSpaceBytes - usableSpaceBytes;
        this.usedPercent = (usedSpaceBytes * 100)/totalSpaceBytes;
    }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getMountPoint() { return mountPoint; }
    public long getTotalSpaceBytes() { return totalSpaceBytes; }
    public long getUsableSpaceBytes() { return usableSpaceBytes; }
    public long getUsedSpaceBytes() { return usedSpaceBytes; }
    public double getUsedPercent() { return usedPercent; }
}
