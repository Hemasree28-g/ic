package com.example.commerce.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.commerce.Service.CouponService;
import com.example.commerce.model.CouponEntity;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private final CouponService service;

    public CouponController(CouponService service) {
        this.service = service;
    }

    // POST - Add coupon
    @PostMapping
    public CouponEntity addCoupon(@RequestBody CouponEntity coupon) {
        return service.addCoupon(coupon);
    }

    // GET - Retrieve all coupons
    @GetMapping
    public List<CouponEntity> getAllCoupons() {
        return service.getAllCoupons();
    }

    // GET - Retrieve coupon by ID
    @GetMapping("/{id}")
    public CouponEntity getCouponById(@PathVariable Long id) {
        return service.getCouponById(id);
    }

    // PUT - Update coupon
    @PutMapping("/{id}")
    public CouponEntity updateCoupon(
            @PathVariable Long id,
            @RequestBody CouponEntity coupon) {
        return service.updateCoupon(id, coupon);
    }

    // DELETE - Delete coupon
    @DeleteMapping("/{id}")
    public String deleteCoupon(@PathVariable Long id) {
        service.deleteCoupon(id);
        return "Coupon deleted successfully";
    }
}