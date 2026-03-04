package com.customers.rewards.dto;

import java.time.Month;
import java.util.Map;

public class RewardResponseDTO {

    private String customerId;
    private Map<Month, Integer> monthlyRewards;
    private int totalRewards;

    public RewardResponseDTO(String customerId,
                             Map<Month, Integer> monthlyRewards,
                             int totalRewards) {
        this.customerId = customerId;
        this.monthlyRewards = monthlyRewards;
        this.totalRewards = totalRewards;
    }

    public String getCustomerId() { return customerId; }
    public Map<Month, Integer> getMonthlyRewards() { return monthlyRewards; }
    public int getTotalRewards() { return totalRewards; }
}