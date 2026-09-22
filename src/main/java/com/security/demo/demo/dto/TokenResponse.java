package com.security.demo.demo.dto;

public class TokenResponse {

	private Long couponId;
	private String couponCode;

	public TokenResponse() {
	}

	public TokenResponse(Long couponId, String couponCode) {
		this.couponId = couponId;
		this.couponCode = couponCode;
	}

	public Long getCouponId() {
		return couponId;
	}

	public void setCouponId(Long couponId) {
		this.couponId = couponId;
	}

	public String getCouponCode() {
		return couponCode;
	}

	public void setCouponCode(String couponCode) {
		this.couponCode = couponCode;
	}
}
