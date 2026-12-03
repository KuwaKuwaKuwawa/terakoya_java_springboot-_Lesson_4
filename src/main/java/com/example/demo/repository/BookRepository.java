package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

  // id の昇順で全件取得 (並び順を固定する)
  List<Book> findAllByOrderByIdAsc();
}
