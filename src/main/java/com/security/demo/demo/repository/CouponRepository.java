package com.security.demo.demo.repository;

import java.util.Optional;

import com.security.demo.demo.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

    @Query(value = "SELECT token_hash FROM coupons WHERE coupon_code = ?1", nativeQuery = true)
    Optional<String> findCouponCode(String token);
}
