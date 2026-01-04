package com.app.service;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class ActiveMQMessageConsumerServiceImpl implements ActiveMQMessageConsumerService {
	
	@JmsListener(destination = "demo-queue")
	@Override
	public void getMessage(String message) {
		System.out.println(message);
	}
}
