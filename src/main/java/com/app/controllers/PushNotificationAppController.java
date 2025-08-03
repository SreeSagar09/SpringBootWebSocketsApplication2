package com.app.controllers;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(path = "/pushNotificationApp")
public class PushNotificationAppController {
	
	@GetMapping(path = "/subscribePage")
	public String getSubscribePage() {
		
		String pageName = null;
		try {
			
			pageName = "userSubscribe";
		} catch (Exception e) {
			pageName = "error";
		}
		return pageName;
	}
	
	@PostMapping(path = "/userToSubscribe", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String userToSubscribe(@RequestParam Map<String, Object> data, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
		
		String pageName = null;
		try {
			String username = data.get("username")!=null?data.get("username").toString().trim():"";
			
			if(username.isEmpty()) {
				pageName = "error";
				
				return pageName;
			}
			
			String requestURL = httpServletRequest.getRequestURL().toString();
			String redirectUrl = requestURL.replace("userToSubscribe", "pushNoticationPage?username="+username);
			
			httpServletResponse.sendRedirect(redirectUrl);
			pageName = null;
		} catch (Exception e) {
			pageName = "error";
		}
		return pageName;
	}
	
	@GetMapping(path = "/pushNoticationPage")
	public String getPushNotificationPage() {
		
		String pageName = null;
		try {
			
			pageName = "notification";
		} catch (Exception e) {
			pageName = "error";
		}
		return pageName;
	}
}
