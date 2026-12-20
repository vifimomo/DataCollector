/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dev.data.collector;

import dev.data.collector.cpu.CPU;
import dev.data.collector.memory.Memory;
import dev.data.collector.network.Network;
import dev.data.collector.storage.Storage;

/**
 *
 * @author victor
 */
public class MetricPayload {
    
    private final CPU cpu;
    private final Memory mem;
    private final Network net;
    private final Storage strg;
    
    public MetricPayload(CPU cpu, Memory mem, Network net, Storage strg){
        
        this.cpu = cpu;
        this.mem = mem;
        this.net = net;
        this.strg = strg;
    }
    public CPU getCPUMetrics(){ return cpu; }
    public Memory getMemoryMetrics(){ return mem; }
    public Network getNetworkMetrics(){ return net; }
    public Storage getStorageMetrics(){ return strg; }
}
