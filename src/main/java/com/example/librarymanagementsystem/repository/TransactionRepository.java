package com.example.librarymanagementsystem.repository;

import com.example.librarymanagementsystem.models.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions,Long> {

}
