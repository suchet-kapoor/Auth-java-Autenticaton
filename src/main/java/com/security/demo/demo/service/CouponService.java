package com.security.demo.demo.service;

import com.security.demo.demo.repository.CouponRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CouponService {

	private final CouponRepository couponRepository;

	public CouponService(CouponRepository couponRepository) {
		this.couponRepository = couponRepository;
	}

	public Optional<String> findCouponCode(String token) {
		return couponRepository.findAll().stream()
				.filter(coupon -> token.equals(coupon.getTokenHash()))
				.map(coupon -> coupon.getCouponCode())
				.findFirst();
	}

}
