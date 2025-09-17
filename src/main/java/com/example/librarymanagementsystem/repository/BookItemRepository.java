package com.example.librarymanagementsystem.repository;

import com.example.librarymanagementsystem.models.BookItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookItemRepository extends JpaRepository<BookItem, Integer> {

}
