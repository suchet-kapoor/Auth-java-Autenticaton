package com.security.demo.demo.service;

import com.security.demo.demo.entity.Coupon;
import com.security.demo.demo.repository.CouponRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CouponService {

	private final CouponRepository couponRepository;
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public CouponService(CouponRepository couponRepository) {
		this.couponRepository = couponRepository;
	}

	public Optional<Coupon> verifyToken(String token) {
		List<Coupon> coupons = couponRepository.findAll();
		for (Coupon c : coupons) {
			String hash = c.getTokenHash();
			if (hash != null && passwordEncoder.matches(token, hash)) {
				return Optional.of(c);
			}
		}
		return Optional.empty();
	}

	public Coupon save(Coupon coupon) {
		return couponRepository.save(coupon);
	}
}
