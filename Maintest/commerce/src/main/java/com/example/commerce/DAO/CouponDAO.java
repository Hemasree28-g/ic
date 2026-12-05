package com.example.commerce.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.commerce.Repository.CouponRepository;
import com.example.commerce.model.CouponEntity;

@Component
public class CouponDAO {

    private final CouponRepository repository;

    public CouponDAO(CouponRepository repository) {
        this.repository = repository;
    }
    public CouponEntity saveCoupon(CouponEntity coupon) {
        return repository.save(coupon);
    }
    public List<CouponEntity> getAllCoupons() {
        return repository.findAll();
    }
    public CouponEntity getCouponById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public CouponEntity updateCoupon(CouponEntity coupon) {
        return repository.save(coupon);
    }
    public void deleteCoupon(Long id) {
        repository.deleteById(id);
    }
    public boolean existsByCouponCode(String couponCode) {
        return repository.existsByCouponCode(couponCode);
    }
}