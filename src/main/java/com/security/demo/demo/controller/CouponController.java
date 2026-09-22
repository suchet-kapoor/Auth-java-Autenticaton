package com.security.demo.demo.controller;

import com.security.demo.demo.dto.TokenRequest;
import com.security.demo.demo.service.CouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/coupon")
public class CouponController {

	private final CouponService couponService;

	public CouponController(CouponService couponService) {
		this.couponService = couponService;
	}

	@PostMapping
	public ResponseEntity<?> redeem(@RequestBody TokenRequest request) {
		String token = request.getToken();
		if (token == null || !token.matches("\\d{6}")) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid token format");
		}

		return couponService.findCouponCode(token)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Coupon not found for token"));
	}
}
