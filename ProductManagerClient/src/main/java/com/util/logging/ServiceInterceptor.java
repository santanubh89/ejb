package com.util.logging;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.SessionContext;
import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;
import javax.xml.ws.WebServiceContext;
import javax.xml.ws.handler.MessageContext;

public class ServiceInterceptor {
	
	@Resource
	SessionContext sessionContext;
	
	@Resource
	WebServiceContext wsContext;
	
	@AroundInvoke
	public Object traceLogging(InvocationContext ctx) throws Exception {
		System.out.println("Calling User: "+sessionContext.getCallerPrincipal().getName());
		
		boolean authenticated = authenticateMessage();
		
		checkParams(ctx);
		
		Log4jManager.printLog("Logging through log4j");
		if(authenticated)
			return calculateTime(ctx);
		else
			throw new SecurityException("Not Authorized!!");
	}
	
	@SuppressWarnings({ "unchecked" })
	public boolean authenticateMessage(){
		MessageContext msgContext = wsContext.getMessageContext();
		Map<String, List<String>> http_headers = (Map<String, List<String>>) msgContext.get(MessageContext.HTTP_REQUEST_HEADERS);
		List<String> userList = (List<String>) http_headers.get("Username");
		List<String> passList = (List<String>) http_headers.get("Password");
		System.out.println("Userlist: "+userList+" Passlist: "+passList);
		if (null!=userList && userList.size()>0 && userList.get(0).equals("heisenberg")) {
			return true;
		}
		return false;
	}

	private Object calculateTime(InvocationContext ctx) throws Exception {
		long start = System.currentTimeMillis();
		try {
			return ctx.proceed();
		} finally {
			StringBuffer timer = new StringBuffer();
			timer.append("Method ");
			timer.append(ctx.getMethod().getName());
			timer.append(" took ");
			timer.append(System.currentTimeMillis() - start);
			timer.append(" ms.");
			System.out.println(timer);
		}
	}

	private void checkParams(InvocationContext ctx) {
		Object[] parameters = ctx.getParameters();
		if (null != parameters && parameters.length > 0) {
			for (Object param : parameters)
				System.out.println("parameter: " + param);
		}
	}
	
}
