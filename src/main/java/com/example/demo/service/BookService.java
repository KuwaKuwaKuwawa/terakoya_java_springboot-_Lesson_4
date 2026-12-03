package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  // (1) 書籍リストの取得
  public List<Book> findAll() {
    return bookRepository.findAllByOrderByIdAsc();
  }

  // (2)(3)(4) は、このあと順番に DB 連携へ書き換えます。
  // それまでは、アプリが起動するように仮の実装にしておきます。

  // (2) 書籍の登録
  public Book add(Book book) {
    book.setId(null); // 新規登録なので、ID は DB に採番させる
    return bookRepository.save(book);
  }

  public void update(Book book) {
  }

  public Boolean delete(Integer id) {
    return false;
  }
}
