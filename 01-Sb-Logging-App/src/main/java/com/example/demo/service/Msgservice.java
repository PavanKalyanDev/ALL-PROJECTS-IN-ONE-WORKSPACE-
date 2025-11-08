package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class Msgservice {
private	Logger logger=LoggerFactory.getLogger(Msgservice.class);
	
	public String getmessage() {
		logger.trace("This is trace msg..");
		logger.debug("thuis debg msg");
		logger.info("getmessage()-started....");
		String msg="elcome to ashok it";
		logger.info("getmessage()-ended....");
		logger.warn("this is arning msg");
		logger.error("this error msg");
		return msg;
	}

}
