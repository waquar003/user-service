package com.learn.userservice;

import java.math.BigDecimal;

public record UserProfileInternalDto(
        Long id,
        String name,
        Integer creditScore,
        BigDecimal annualIncome,
        BigDecimal totalAssets
) {}
