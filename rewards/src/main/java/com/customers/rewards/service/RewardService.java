package com.customers.rewards.service;

import com.customers.rewards.dto.RewardResponseDTO;

import java.time.LocalDate;

public interface RewardService {

    RewardResponseDTO calculateRewards(String customerId,
                                       LocalDate startDate,
                                       LocalDate endDate);
}