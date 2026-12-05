package com.example.commerce.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.commerce.DAO.CouponDAO;
import com.example.commerce.model.CouponEntity;

@Service
public class CouponService {

    private final CouponDAO dao;

    public CouponService(CouponDAO dao) {
        this.dao = dao;
    }
    public CouponEntity addCoupon(CouponEntity coupon) {

        if (dao.existsByCouponCode(coupon.getCouponCode())) {
            throw new IllegalArgumentException("Coupon code already exists");
        }

        return dao.saveCoupon(coupon);
    }
    public List<CouponEntity> getAllCoupons() {
        return dao.getAllCoupons();
    }
    public CouponEntity getCouponById(Long id) {

        CouponEntity coupon = dao.getCouponById(id);

        if (coupon == null) {
            throw new IllegalArgumentException("Coupon not found with ID: " + id);
        }

        return coupon;
    }
    public CouponEntity updateCoupon(Long id, CouponEntity coupon) {

        CouponEntity existing = getCouponById(id);

        if (!existing.getCouponCode().equalsIgnoreCase(coupon.getCouponCode())
                && dao.existsByCouponCode(coupon.getCouponCode())) {
            throw new IllegalArgumentException("Coupon code already exists");
        }
        existing.setCouponCode(coupon.getCouponCode());
        existing.setDescription(coupon.getDescription());
        existing.setDiscountPercentage(coupon.getDiscountPercentage());
        existing.setMinimumOrderAmount(coupon.getMinimumOrderAmount());
        existing.setExpiryDate(coupon.getExpiryDate());
        existing.setIsActive(coupon.getIsActive());

        return dao.updateCoupon(existing);
    }
    public boolean deleteCoupon(Long id) {
        getCouponById(id);
        dao.deleteCoupon(id);
        return true;
    }
}