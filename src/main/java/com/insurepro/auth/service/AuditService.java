package com.insurepro.auth.service;

import com.insurepro.auth.entity.AuditLog;
import com.insurepro.auth.repository.AuditLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

	private final AuditLogRepository auditRepo;

	public AuditService(AuditLogRepository auditRepo) {
		this.auditRepo = auditRepo;
	}

	@Async
	public void log(Long userId, String email, String action, HttpServletRequest req) {
		auditRepo.save(AuditLog.builder().userId(userId).email(email).action(action).ipAddress(getClientIp(req))
				.userAgent(req.getHeader("User-Agent")).build());
	}

	private String getClientIp(HttpServletRequest req) {
		String xff = req.getHeader("X-Forwarded-For");
		return (xff != null && !xff.isEmpty()) ? xff.split(",")[0].trim() : req.getRemoteAddr();
	}
}