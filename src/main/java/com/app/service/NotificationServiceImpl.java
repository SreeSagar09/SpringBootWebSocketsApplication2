package com.app.service;

import java.beans.SimpleBeanInfo;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.app.dtos.Notification;

@Service
public class NotificationServiceImpl implements NotificationService {
	
	@Autowired
	private SimpMessagingTemplate simpMessagingTemplate;
	
	@Override
	public boolean sendNotification(Notification notification) {
		
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-YYYY hh:mm:ss a");
			
			notification.setTimeStamp(simpleDateFormat.format(new Date()));
			notification.setTo(notification.getTo().trim());
			
			simpMessagingTemplate.convertAndSend("/topic/specificUser/"+notification.getTo(), notification);
			
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}
