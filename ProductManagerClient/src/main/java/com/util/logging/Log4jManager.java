package com.util.logging;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

public class Log4jManager {
	
	static Logger log;
	
	static{
		if(null == log){
			log = Logger.getLogger("ServiceLogging");
			log.setLevel(Level.DEBUG);
		}
	}

	public static void printLog(Object obj){
		log.debug(obj);
	}
	
}
