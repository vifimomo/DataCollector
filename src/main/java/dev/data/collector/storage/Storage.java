/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector.storage;

import java.util.Collections;
import java.util.List;

/**
 *
 * @author victor
 */
public class Storage {
    
    private final List<DiskStoreInfo> disks;
    private final List<FileStoreInfo> fileStore;
    private final long timestamp;
    
    public Storage(List<DiskStoreInfo> disks, List<FileStoreInfo> fileStore, long timestamp){
        
        this.disks = Collections.unmodifiableList(disks);
        this.fileStore = Collections.unmodifiableList(fileStore);
        this.timestamp = timestamp;
    }
    public List<DiskStoreInfo> getDisks() { return disks; }
    public List<FileStoreInfo> getFileStores() { return fileStore; }
    public long getTimestamp() { return timestamp; }
}