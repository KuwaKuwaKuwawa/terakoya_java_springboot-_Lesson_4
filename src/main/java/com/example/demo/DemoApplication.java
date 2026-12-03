package com.example.demo;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

  public static void main(String[] args) {
    SpringApplication.run(DemoApplication.class, args);
  }

  // 初期データの登録 (データが空のときだけ)
  @Bean
  CommandLineRunner initData(BookRepository bookRepository) {
    return args -> {
      if (bookRepository.count() == 0) {
        bookRepository.save(new Book(null, "本1", "著者1"));
        bookRepository.save(new Book(null, "本2", "著者2"));
        bookRepository.save(new Book(null, "本3", "著者3"));
      }
    };
  }
}
