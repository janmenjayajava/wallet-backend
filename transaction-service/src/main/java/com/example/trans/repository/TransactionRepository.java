package com.example.trans.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.trans.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
	List<Transaction> findByUserId(Long userId);

    @Query("select month(t.txnTime) as month, sum(t.amount) as total " +
           "from Transaction t " +
           "where t.userId = :userId and year(t.txnTime) = :year " +
           "group by month(t.txnTime)")
    List<Object[]> findMonthlySummary(Long userId, int year);

}
