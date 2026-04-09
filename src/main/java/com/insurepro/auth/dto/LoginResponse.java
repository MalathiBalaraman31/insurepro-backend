package com.insurepro.auth.dto;

import com.insurepro.auth.enums.Role;

public class LoginResponse {

	private String accessToken;
	private String refreshToken;
	private String tokenType = "Bearer";
	private long expiresIn;
	private Long userId;
	private String name;
	private String email;
	private Role role;

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public long getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(long expiresIn) {
		this.expiresIn = expiresIn;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private final LoginResponse res = new LoginResponse();

		public Builder accessToken(String val) {
			res.accessToken = val;
			return this;
		}

		public Builder refreshToken(String val) {
			res.refreshToken = val;
			return this;
		}

		public Builder tokenType(String val) {
			res.tokenType = val;
			return this;
		}

		public Builder expiresIn(long val) {
			res.expiresIn = val;
			return this;
		}

		public Builder userId(Long val) {
			res.userId = val;
			return this;
		}

		public Builder name(String val) {
			res.name = val;
			return this;
		}

		public Builder email(String val) {
			res.email = val;
			return this;
		}

		public Builder role(Role val) {
			res.role = val;
			return this;
		}

		public LoginResponse build() {
			return res;
		}
	}
}
