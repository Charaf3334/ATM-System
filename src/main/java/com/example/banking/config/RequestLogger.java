package com.example.banking.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RequestLogger extends OncePerRequestFilter {

	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
		String date = LocalDateTime.now(ZoneOffset.UTC).format(this.formatter);
		long start = System.nanoTime();
		boolean completed = false;
		try
		{
			chain.doFilter(request, response);
			completed = true;
		}
		finally
		{
			long ms = Math.round((System.nanoTime() - start) / 1e6);
			int code = completed ? response.getStatus() : 500;
			HttpStatus status = HttpStatus.resolve(code);
			String reason = status == null ? "" : status.getReasonPhrase();
			String url = request.getRequestURI();
			if (request.getQueryString() != null)
				url += "?" + request.getQueryString();
			System.out.println("[" + date + "] - [" + request.getMethod() + "] " + url + " - " + code + " " + reason + " - " + this.getClientIp(request) + " - " + ms + " ms");
		}
	}

	private String getClientIp(HttpServletRequest request) {
		String cfIp = request.getHeader("cf-connecting-ip");
		if (cfIp != null)
			return cfIp;
		String ip = request.getRemoteAddr();
		if (ip.equals("0:0:0:0:0:0:0:1") || ip.equals("::1"))
			return "127.0.0.1";
		return ip;
	}
}