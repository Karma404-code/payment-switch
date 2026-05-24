package com.mnps.payment.qr.entity;
public record Merchant(long id,
                       String name,
                       int categoryCode,
                       String city,
                       String countryCode,
                       String postalCode) {}
