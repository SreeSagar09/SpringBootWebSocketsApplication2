package com.app.controllers;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dtos.Notification;
import com.app.service.NotificationService;

@RestController
@RequestMapping(path = "/notification")
public class NotificationController {
	
	@Autowired
	private NotificationService notificationService;
	
	@PostMapping(path = "/sendNotification")
	public ResponseEntity<Map<String, Object>> sendNotification(@RequestBody Notification notification){
		
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Map<String, Object> errorMap = new LinkedHashMap<>();
			
			if(notification.getFrom() == null || notification.getFrom().isBlank()) {
				errorMap.put("from", "From is required.");
			}
			
			if(notification.getTo() == null || notification.getTo().isBlank()) {
				errorMap.put("to", "To is required.");
			}
			
			if(notification.getContent() == null || notification.getContent().isBlank()) {
				errorMap.put("content", "Content is required.");
			}
			
			if(errorMap.isEmpty()) {
				boolean isNotificationSent = notificationService.sendNotification(notification);
				
				Map<String, Object> responseMap = Map.of("status", isNotificationSent?"Notification send successfully":"Somthing is going wrong.");
				
				responseEntity = new ResponseEntity<Map<String,Object>>(responseMap, HttpStatus.OK);
			}else {
				responseEntity = new ResponseEntity<Map<String,Object>>(errorMap, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
}
