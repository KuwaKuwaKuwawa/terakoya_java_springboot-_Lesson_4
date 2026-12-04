package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

  // (2) 書籍の登録
  public Book add(Book book) {
    book.setId(null); // 新規登録なので、ID は DB に採番させる
    return bookRepository.save(book);
  }

  // (3) 書籍の編集
  @Transactional
  public void update(Book book) {
    if (book.getId() != null && bookRepository.existsById(book.getId())) {
      bookRepository.save(book);
    }
  }

  // (4) 書籍の削除
  @Transactional
  public Boolean delete(Integer id) {
    if (id == null || !bookRepository.existsById(id)) {
      return false;
    }
    bookRepository.deleteById(id);
    return true;
  }

  // 演習問題1-1： 著者名で書籍を検索
  public List<Book> search(String author) {
    if (author == null || author.isBlank()) {
      return bookRepository.findAllByOrderByIdAsc();
    }
    return bookRepository.findByAuthorContainingOrderByIdAsc(author);
  }
}
