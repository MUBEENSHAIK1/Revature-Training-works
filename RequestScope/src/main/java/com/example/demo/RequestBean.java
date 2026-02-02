package com.example.demo;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

@Component
@RequestMapping
public class RequestBean {
	private String requstId;
	
	public RequestBean() {
		this.requstId= UUID.randomUUID().toString();
		System.out.println(" RequestBean Created :  "+this.hashCode());
	}
	
	public String getRequestId() {
		return requstId;
	}

}
