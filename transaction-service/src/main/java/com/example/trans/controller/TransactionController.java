package com.example.trans.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.trans.entity.Transaction;
import com.example.trans.service.TransactionService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
//@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction create(@RequestBody Transaction txn) {
        return service.create(txn);
    }

    @GetMapping("/user/{userId}")
    public List<Transaction> byUser(@PathVariable Long userId) {
        return service.byUser(userId);
    }

    @GetMapping("/user/{userId}/summary")
    public List<Map<String, Object>> monthlySummary(@PathVariable Long userId,
                                                    @RequestParam int year) {
        return service.monthlySummary(userId, year);
    }
}

