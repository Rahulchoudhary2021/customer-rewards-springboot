package com.customers.rewards.service;

import com.customers.rewards.dto.RewardResponseDTO;
import com.customers.rewards.entity.Transaction;
import com.customers.rewards.exception.CustomerNotFoundException;
import com.customers.rewards.exception.InvalidDateRangeException;
import com.customers.rewards.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardServiceImpl implements RewardService {

    private final TransactionRepository repository;

    public RewardServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public RewardResponseDTO calculateRewards(String customerId,
                                              LocalDate startDate,
                                              LocalDate endDate) {

        if (startDate.isAfter(endDate)) {
            throw new InvalidDateRangeException("Start date cannot be after end date");
        }

        List<Transaction> transactions =
                repository.findByCustomerIdAndTransactionDateBetween(
                        customerId, startDate, endDate);

        if (transactions.isEmpty()) {
            throw new CustomerNotFoundException("No transactions found for given customer and date range");
        }

        Map<Month, Integer> monthlyRewards =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                t -> t.getTransactionDate().getMonth(),
                                Collectors.summingInt(
                                        t -> calculateReward(t.getAmount())
                                )));

        int total = monthlyRewards.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();

        return new RewardResponseDTO(customerId, monthlyRewards, total);
    }

    private int calculateReward(BigDecimal amount) {

        int reward = 0;
        int amt = amount.intValue();

        if (amt > 100) {
            reward += (amt - 100) * 2;
            reward += 50;
        } else if (amt > 50) {
            reward += (amt - 50);
        }

        return reward;
    }
}