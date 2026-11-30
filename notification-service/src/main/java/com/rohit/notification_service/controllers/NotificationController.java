package com.rohit.notification_service.controllers;


import com.rohit.notification_service.dtos.Response;
import com.rohit.notification_service.dtos.UserDto;
import com.rohit.notification_service.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/notification")
@RestController
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Response<Void>> sendNotification(@RequestBody UserDto userDto){

        notificationService.sendNotification(userDto);

        return ResponseEntity.ok(new Response<>(
                null,
                "Notification is send successfully",
                true
        ));

    }

}
