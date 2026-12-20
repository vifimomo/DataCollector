
package dev.data.collector.network;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public class Network implements Serializable{
    
    private static final long serialVersionUID = 1L;

    private final List<NetworkInterfaceInfo> interfaces;
    private final long timestamp; 

    public Network(List<NetworkInterfaceInfo> interfaces, long timestamp) {
        this.interfaces = Collections.unmodifiableList(interfaces);
        this.timestamp  = timestamp;
    }

    public List<NetworkInterfaceInfo> getInterfaces() { return interfaces; }
    public long getTimestamp()                        { return timestamp; }
}