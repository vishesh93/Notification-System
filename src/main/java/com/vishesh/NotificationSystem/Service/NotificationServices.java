package com.vishesh.NotificationSystem.Service;

import com.vishesh.NotificationSystem.Dto.NotificationDto;
import com.vishesh.NotificationSystem.Entity.Appuser;
import com.vishesh.NotificationSystem.Entity.Notification;
import com.vishesh.NotificationSystem.Repository.NotificationRepository;
import com.vishesh.NotificationSystem.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.MailSender;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor

@Data

public class NotificationServices {
    private final NotificationRepository notificationRepository;
    private final MailService mailservice;
    private final UserRepository userRepository;

    public String SendNotification(NotificationDto notification) throws InterruptedException {

        Notification notificationEntity = Notification.builder()
                .message(notification.getMessage())
                . username(notification.getUsername()).
                  status("false").
                build();

        Appuser appuser = userRepository.findByUsername(notification.getUsername());

        if(appuser == null){
            throw new IllegalArgumentException("User not found with username: " + notification.getUsername());
        }

         mailservice.sendEmail(notificationEntity, appuser);



          return "notification for user: " + notification.getUsername()+" is triggered";

    }

    public List<String> getNotifications(String user){
        List<Notification> noti = notificationRepository.findByUsername(user);

        if(noti.isEmpty()){
            throw new IllegalArgumentException("User doesn't exist");
        }
        List<String> notifications = new ArrayList<>();
        for(Notification notificationEntity : noti){
            notifications.add(notificationEntity.getMessage());
        }
        return notifications;

    }

}
