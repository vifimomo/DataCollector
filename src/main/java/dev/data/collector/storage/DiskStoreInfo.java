/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.storage;

/**
 *
 * @author victor
 */
public class DiskStoreInfo {
    
    //Static information
    private final String name;
    private final String model;
    private final String serial;
    private final long sizeBytes;
    
    //Acumulative counters
    private final long reads;
    private final long readBytes;
    private final long writes;
    private final long writeBytes;
    private final long transferTimeMs;
    
    //Rate calc per seconds
    private final double readsPerSec;
    private final double readBytesPerSec;
    private final double writesPerSec;
    private final double writeBytesPerSec;
    private final double utilizationPercent;
    
    public DiskStoreInfo(String name, String model, String serial, long sizeBytes,
                         long reads, long readBytes, long writes, long writeBytes,
                         long transferTimeMs,
                         double readsPerSec, double readBytesPerSec,
                         double writesPerSec, double writeBytesPerSec,
                         double utilizationPercent) {
        this.name = name;
        this.model = model;
        this.serial = serial;
        this.sizeBytes = sizeBytes;
        this.reads = reads;
        this.readBytes = readBytes;
        this.writes = writes;
        this.writeBytes = writeBytes;
        this.transferTimeMs = transferTimeMs;
        this.readsPerSec = readsPerSec;
        this.readBytesPerSec = readBytesPerSec;
        this.writesPerSec = writesPerSec;
        this.writeBytesPerSec = writeBytesPerSec;
        this.utilizationPercent = utilizationPercent;
    } 
    public String getName() { return name; }
    public String getModel() { return model; }
    public String getSerial() { return serial; }
    public long getSizeBytes() { return sizeBytes; }
    public long getReads() { return reads; }
    public long getReadBytes() { return readBytes; }
    public long getWrites() { return writes; }
    public long getWriteBytes() { return writeBytes; }
    public long getTransferTimeMs() { return transferTimeMs; }
    public double getReadsPerSec() { return readsPerSec; }
    public double getReadBytesPerSec() { return readBytesPerSec; }
    public double getWritesPerSec() { return writesPerSec; }
    public double getWriteBytesPerSec() { return writeBytesPerSec; }
    public double getUtilizationPercent() { return utilizationPercent; }
}
