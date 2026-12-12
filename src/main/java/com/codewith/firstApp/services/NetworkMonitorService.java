package com.codewith.firstApp.services;

import com.codewith.firstApp.models.Device;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NetworkMonitorService {

    private final AlarmService alarmService;

    public NetworkMonitorService(AlarmService alarmService) {
        this.alarmService = alarmService;
    }

    public void checkDevice(Device device) {

        String previousStatus = device.getStatus();

        long startTime = System.currentTimeMillis();

        try {
            InetAddress address =
                    InetAddress.getByName(device.getIpAddress());

            boolean reachable = address.isReachable(3000);

            long responseTime =
                    System.currentTimeMillis() - startTime;

            if (reachable) {
                device.setStatus("Online");
                device.setResponseTime(responseTime);
            } else {
                device.setStatus("Offline");
                device.setResponseTime(-1);
            }

        } catch (Exception e) {
            device.setStatus("Offline");
            device.setResponseTime(-1);
        }

        String checkedTime = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        device.setLastChecked(checkedTime);

        String currentStatus = device.getStatus();

        if ("Online".equalsIgnoreCase(previousStatus)
                && "Offline".equalsIgnoreCase(currentStatus)) {

            alarmService.saveAlarm(
                    device,
                    "Device went Offline",
                    "MAJOR"
            );

        } else if ("Offline".equalsIgnoreCase(previousStatus)
                && "Online".equalsIgnoreCase(currentStatus)) {

            alarmService.saveAlarm(
                    device,
                    "Device is back Online",
                    "RECOVERY"
            );
        }
    }

    public void checkAllDevices(List<Device> devices) {
        for (Device device : devices) {
            checkDevice(device);
        }
    }

    public Map<String, Object> getMonitoringSummary(List<Device> devices) {

        long total = devices.size();

        long online = devices.stream()
                .filter(d -> "Online".equalsIgnoreCase(d.getStatus()))
                .count();

        long offline = total - online;

        double averageResponseTime = devices.stream()
                .filter(d -> d.getResponseTime() >= 0)
                .mapToLong(Device::getResponseTime)
                .average()
                .orElse(0.0);

        Map<String, Object> summary = new HashMap<>();

        summary.put("totalDevices", total);
        summary.put("onlineDevices", online);
        summary.put("offlineDevices", offline);
        summary.put("averageResponseTime", averageResponseTime);

        return summary;
    }
}