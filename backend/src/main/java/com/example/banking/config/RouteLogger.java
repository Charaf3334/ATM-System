package com.example.banking.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.springframework.beans.factory.annotation.Value;

@Component
public class RouteLogger {

	private final RequestMappingHandlerMapping mapping;
	private final String port;

	public RouteLogger(RequestMappingHandlerMapping mapping, @Value("${server.port}") String port) {
		this.mapping = mapping;
		this.port = port;
	}

	@EventListener(ApplicationReadyEvent.class)
	public void printRoutes() {
		for (RequestMappingInfo info : this.mapping.getHandlerMethods().keySet()) 
		{
			for (String path : info.getPatternValues()) 
			{
				if (!path.equals("/error"))
					System.out.println("Mapped " + info.getMethodsCondition().getMethods() + " /api" + path);
			}
		}
		System.out.println("Server running on port " + this.port + "\n-----------------------------");
	}
}