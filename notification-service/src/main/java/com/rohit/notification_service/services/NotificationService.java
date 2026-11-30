package com.rohit.notification_service.services;


import com.rohit.notification_service.dtos.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationService {

    public void sendNotification(UserDto userDto){
        log.info("Notification is send to user : " + userDto.getName());
        System.out.println("Notification is send to user : " + userDto.getName());
    }

}
