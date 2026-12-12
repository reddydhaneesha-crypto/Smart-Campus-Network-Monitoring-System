package com.codewith.firstApp.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "alarms")
public class Alarm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int deviceId;
    private String deviceName;
    private String ipAddress;
    private String message;
    private String severity;
    private LocalDateTime alarmTime;

    public Alarm() {
    }

    public Alarm(int deviceId, String deviceName,
                 String ipAddress, String message,
                 String severity, LocalDateTime alarmTime) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.ipAddress = ipAddress;
        this.message = message;
        this.severity = severity;
        this.alarmTime = alarmTime;
    }

    public int getId() { return id; }
    public int getDeviceId() { return deviceId; }
    public String getDeviceName() { return deviceName; }
    public String getIpAddress() { return ipAddress; }
    public String getMessage() { return message; }
    public String getSeverity() { return severity; }
    public LocalDateTime getAlarmTime() { return alarmTime; }
}
