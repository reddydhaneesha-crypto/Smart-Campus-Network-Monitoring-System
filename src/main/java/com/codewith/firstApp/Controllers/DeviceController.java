package com.codewith.firstApp.Controllers;

import com.codewith.firstApp.models.Device;
import com.codewith.firstApp.services.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    // Get all devices
    @GetMapping
    public List<Device> getAllDevices() {
        return deviceService.getAllDevices();
    }

    // Get device details by ID
    @GetMapping("/{id}")
    public Device getDeviceById(@PathVariable int id) {
        return deviceService.getDeviceById(id);
    }

    // Add a new device
    @PostMapping
    public String addDevice(@RequestBody Device device) {

        boolean added = deviceService.addDevice(device);

        if (added) {
            return "Device added successfully!";
        }

        return "Device ID already exists!";
    }

    // Edit an existing device
    @PutMapping("/{id}")
    public String updateDevice(
            @PathVariable int id,
            @RequestBody Device device) {

        boolean updated = deviceService.updateDevice(id, device);

        if (updated) {
            return "Device updated successfully!";
        }

        return "Device not found!";
    }

    // Search devices by name or IP address
    @GetMapping("/search")
    public List<Device> searchDevices(
            @RequestParam(required = false) String keyword) {

        return deviceService.searchDevices(keyword);
    }

    // Filter devices by type and status
    @GetMapping("/filter")
    public List<Device> filterDevices(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status) {

        return deviceService.filterDevices(type, status);
    }

    // Delete a device
    @DeleteMapping("/{id}")
    public String deleteDevice(@PathVariable int id) {

        boolean deleted = deviceService.deleteDevice(id);

        if (deleted) {
            return "Device deleted successfully!";
        }

        return "Device not found!";
    }
}