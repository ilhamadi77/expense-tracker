package com.irawan.expensetracker.repository;

import com.irawan.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {


    @Query(value = """
        SELECT c.name, SUM(e.amount) as total
        FROM expenses e
        JOIN categories c ON e.category_id = c.id
        GROUP BY c.name
        ORDER BY total DESC
        LIMIT 3
    """, nativeQuery = true)
    List<Object[]> findTop3Categories();

    @Query(value = """
        SELECT DATE_TRUNC('month', date) as month,
               SUM(amount) as total
        FROM expenses
        GROUP BY month
        ORDER BY month
    """, nativeQuery = true)
    List<Object[]> getMonthlySummary();
}
