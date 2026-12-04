package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

  // id の昇順で全件取得 (並び順を固定する)
  List<Book> findAllByOrderByIdAsc();

  // 著者名に、入力した文字を含む書籍を、id の昇順で取得
  List<Book> findByAuthorContainingOrderByIdAsc(String author);

  List<Book> findByTitleAndAuthor(String title, String author);
}
