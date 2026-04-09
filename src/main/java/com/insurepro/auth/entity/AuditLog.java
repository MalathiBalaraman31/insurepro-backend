package com.insurepro.auth.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
public class AuditLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long auditId;

	private Long userId;
	private String email;
	private String action;
	private String ipAddress;
	private String userAgent;

	@Column(nullable = false)
	private LocalDateTime timestamp;

	@PrePersist
	public void prePersist() {
		this.timestamp = LocalDateTime.now();
	}

	public Long getAuditId() {
		return auditId;
	}

	public void setAuditId(Long auditId) {
		this.auditId = auditId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private final AuditLog log = new AuditLog();

		public Builder userId(Long userId) {
			log.userId = userId;
			return this;
		}

		public Builder email(String email) {
			log.email = email;
			return this;
		}

		public Builder action(String action) {
			log.action = action;
			return this;
		}

		public Builder ipAddress(String ip) {
			log.ipAddress = ip;
			return this;
		}

		public Builder userAgent(String ua) {
			log.userAgent = ua;
			return this;
		}

		public AuditLog build() {
			return log;
		}
	}
}
