package com.example.trans.service;

import java.util.List;
import java.util.Map;

import com.example.trans.entity.Transaction;

public interface TransactionService {


    Transaction create(Transaction txn);

    List<Transaction> byUser(Long userId);

    List<Map<String, Object>> monthlySummary(Long userId, int year);
}
