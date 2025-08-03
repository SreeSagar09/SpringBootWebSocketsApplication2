package com.app.service;

import com.app.dtos.Notification;

public interface NotificationService {
	public boolean sendNotification(Notification notification);
}
