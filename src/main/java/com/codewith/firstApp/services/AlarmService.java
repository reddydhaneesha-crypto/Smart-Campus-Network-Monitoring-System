package com.codewith.firstApp.services;

import com.codewith.firstApp.models.Alarm;
import com.codewith.firstApp.models.Device;
import com.codewith.firstApp.repositories.AlarmRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlarmService {

    private final AlarmRepository alarmRepository;

    public AlarmService(AlarmRepository alarmRepository) {
        this.alarmRepository = alarmRepository;
    }

    public void saveAlarm(Device device, String message, String severity) {

        Alarm alarm = new Alarm(
                device.getId(),
                device.getDeviceName(),
                device.getIpAddress(),
                message,
                severity,
                LocalDateTime.now()
        );

        alarmRepository.save(alarm);
    }

    public List<Alarm> getAllAlarms() {
        return alarmRepository.findAll();
    }
}