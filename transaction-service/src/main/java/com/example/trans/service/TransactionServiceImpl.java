package com.example.trans.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.trans.entity.Transaction;
import com.example.trans.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

	  private final TransactionRepository repo;

	    public TransactionServiceImpl(TransactionRepository repo) {
	        this.repo = repo;
	    }

	    @Override
	    public Transaction create(Transaction txn) {
	        if (txn.getTxnTime() == null) {
	            txn.setTxnTime(LocalDateTime.now());
	        }
	        return repo.save(txn);
	    }

	    @Override
	    public List<Transaction> byUser(Long userId) {
	        return repo.findByUserId(userId);
	    }

	    @Override
	    public List<Map<String, Object>> monthlySummary(Long userId, int year) {
	        List<Object[]> rows = repo.findMonthlySummary(userId, year);
	        List<Map<String, Object>> result = new ArrayList<>();
	        for (Object[] row : rows) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("month", row[0]);
	            map.put("total", row[1]);
	            result.add(map);
	        }
	        return result;
	    }

}
