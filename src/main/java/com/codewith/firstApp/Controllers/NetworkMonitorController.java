package com.codewith.firstApp.Controllers;

import com.codewith.firstApp.services.DeviceService;
import com.codewith.firstApp.services.NetworkMonitorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitoring")
public class NetworkMonitorController {

    private final DeviceService deviceService;
    private final NetworkMonitorService networkMonitorService;

    public NetworkMonitorController(
            DeviceService deviceService,
            NetworkMonitorService networkMonitorService) {

        this.deviceService = deviceService;
        this.networkMonitorService = networkMonitorService;
    }

    @PostMapping("/check")
    public String checkAllDevices() {
        deviceService.checkAllDevices();
        return "Network monitoring check completed!";
    }

    @GetMapping("/status")
    public Object getMonitoringStatus() {
        return deviceService.getAllDevices();
    }

    @GetMapping("/summary")
    public Object getMonitoringSummary() {
        return networkMonitorService.getMonitoringSummary(
                deviceService.getAllDevices()
        );
    }
}