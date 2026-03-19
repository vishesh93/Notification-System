package com.vishesh.NotificationSystem.Controller;
import com.vishesh.NotificationSystem.Dto.NotificationDto;
import com.vishesh.NotificationSystem.Service.NotificationServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
public class NotificationController {
    @Autowired
    NotificationServices notificationService;
@PostMapping("/send")
public String sendNotification(@RequestBody NotificationDto notification) throws InterruptedException {
  return  notificationService.SendNotification(notification);
}

@GetMapping("/{user}/noti")
public List<String> getNotifications(@PathVariable String user) {

     return  notificationService.getNotifications(user);
}

}












