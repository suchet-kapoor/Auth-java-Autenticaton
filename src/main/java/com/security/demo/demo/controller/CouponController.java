package com.security.demo.demo.controller;

import com.security.demo.demo.dto.TokenRequest;
import com.security.demo.demo.dto.TokenResponse;
import com.security.demo.demo.entity.Coupon;
import com.security.demo.demo.service.CouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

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

		Optional<Coupon> found = couponService.verifyToken(token);
		if (found.isPresent()) {
			Coupon c = found.get();
			TokenResponse resp = new TokenResponse(c.getId(), c.getCouponCode());
			return ResponseEntity.ok(resp);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Coupon not found for token");
	}
}
