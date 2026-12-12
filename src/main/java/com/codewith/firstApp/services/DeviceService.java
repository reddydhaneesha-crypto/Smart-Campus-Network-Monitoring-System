package com.codewith.firstApp.services;

import com.codewith.firstApp.models.Device;
import com.codewith.firstApp.repositories.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;
    private final NetworkMonitorService networkMonitorService;

    public DeviceService(
            DeviceRepository deviceRepository,
            NetworkMonitorService networkMonitorService) {

        this.deviceRepository = deviceRepository;
        this.networkMonitorService = networkMonitorService;

        // Add sample devices only when the database is empty
        if (deviceRepository.count() == 0) {

            deviceRepository.saveAll(List.of(
                    new Device(1, "Campus Router 1",
                            "192.168.1.1", "Router", "Online"),

                    new Device(2, "Campus Switch 1",
                            "192.168.1.2", "Switch", "Online"),

                    new Device(3, "Library Switch",
                            "192.168.1.3", "Switch", "Offline")
            ));
        }
    }

    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    public Device getDeviceById(int id) {
        return deviceRepository.findById(id).orElse(null);
    }

    public boolean addDevice(Device device) {

        if (deviceRepository.existsById(device.getId())) {
            return false;
        }

        deviceRepository.save(device);
        return true;
    }

    public boolean deleteDevice(int id) {

        if (!deviceRepository.existsById(id)) {
            return false;
        }

        deviceRepository.deleteById(id);
        return true;
    }

    public boolean updateDevice(int id, Device updatedDevice) {

        Device existingDevice = getDeviceById(id);

        if (existingDevice == null) {
            return false;
        }

        existingDevice.setDeviceName(updatedDevice.getDeviceName());
        existingDevice.setIpAddress(updatedDevice.getIpAddress());
        existingDevice.setDeviceType(updatedDevice.getDeviceType());
        existingDevice.setStatus(updatedDevice.getStatus());

        deviceRepository.save(existingDevice);
        return true;
    }

    public List<Device> searchDevices(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllDevices();
        }

        String searchText = keyword.trim().toLowerCase();

        return getAllDevices().stream()
                .filter(device ->
                        device.getDeviceName().toLowerCase().contains(searchText)
                        || device.getIpAddress().toLowerCase().contains(searchText))
                .collect(Collectors.toList());
    }

    public List<Device> filterDevices(String type, String status) {

        return getAllDevices().stream()
                .filter(device -> type == null || type.isEmpty()
                        || device.getDeviceType().equalsIgnoreCase(type))
                .filter(device -> status == null || status.isEmpty()
                        || device.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public void checkAllDevices() {

        List<Device> devices = getAllDevices();

        networkMonitorService.checkAllDevices(devices);

        deviceRepository.saveAll(devices);
    }
}