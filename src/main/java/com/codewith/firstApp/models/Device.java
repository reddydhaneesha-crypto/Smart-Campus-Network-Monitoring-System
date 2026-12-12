package com.codewith.firstApp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    private int id;

    private String deviceName;
    private String ipAddress;
    private String deviceType;
    private String status;
    private String lastChecked;
    private long responseTime;

    public Device() {
    }

    public Device(int id, String deviceName, String ipAddress,
                  String deviceType, String status) {
        this.id = id;
        this.deviceName = deviceName;
        this.ipAddress = ipAddress;
        this.deviceType = deviceType;
        this.status = status;
        this.lastChecked = "Not checked yet";
        this.responseTime = -1;
    }

    public int getId() { return id; }
    public String getDeviceName() { return deviceName; }
    public String getIpAddress() { return ipAddress; }
    public String getDeviceType() { return deviceType; }
    public String getStatus() { return status; }
    public String getLastChecked() { return lastChecked; }
    public long getResponseTime() { return responseTime; }

    public void setId(int id) { this.id = id; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
    public void setStatus(String status) { this.status = status; }
    public void setLastChecked(String lastChecked) { this.lastChecked = lastChecked; }
    public void setResponseTime(long responseTime) { this.responseTime = responseTime; }
}