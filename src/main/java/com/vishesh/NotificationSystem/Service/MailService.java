package com.vishesh.NotificationSystem.Service;

import com.vishesh.NotificationSystem.Dto.NotificationDto;
import com.vishesh.NotificationSystem.Entity.Appuser;
import com.vishesh.NotificationSystem.Entity.Notification;
import com.vishesh.NotificationSystem.Repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Async
@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;

    public void sendEmail(Notification notification,Appuser user) throws InterruptedException {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(user.getEmail());
        mail.setSubject("Notification system");
        mail.setText(notification.getMessage());

        int attempts = 0;

        while(attempts < 3){
            try{
                mailSender.send(mail);
                notification.setStatus("succcess");
                break;
            }catch(Exception e){
                notification.setStatus("failed");
                attempts++;
                Thread.sleep(2000);
            }
        }
        notificationRepository.save(notification);


    }
}