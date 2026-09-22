package com.security.demo.demo.repository;

import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CouponRepository {

    private final JdbcTemplate jdbcTemplate;

    public CouponRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<String> findCouponCode(String token) {
        return jdbcTemplate.query(
                "SELECT coupon_code FROM coupons WHERE token_hash = ?",
                preparedStatement -> preparedStatement.setString(1, token),
                resultSet -> resultSet.next()
                        ? Optional.ofNullable(resultSet.getString("coupon_code"))
                        : Optional.empty());
    }
}
