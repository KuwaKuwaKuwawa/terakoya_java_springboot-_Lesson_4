package com.example.demo.controller;

import com.example.demo.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.model.Book;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  // 演習問題1-1：書籍リストの表示
  @GetMapping
  public String list(@RequestParam(required = false) String author, Model model) {
    model.addAttribute("books", bookService.search(author));
    model.addAttribute("author", author); // 検索欄に入力値を残すため
    return "books";
  }
  // (1) 書籍リストの表示
  // @GetMapping
  // public String list(Model model) {
  // model.addAttribute("books", bookService.findAll());
  // return "books";
  // }

  // (2) 書籍の登録
  @PostMapping("/add")
  public String add(@ModelAttribute Book book) {
    bookService.add(book);
    return "redirect:/books";
  }

  // (3) 書籍の編集
  @PostMapping("/edit")
  public String edit(@ModelAttribute Book book) {
    bookService.update(book);
    return "redirect:/books";
  }

  // (4) 書籍の削除
  @PostMapping("/delete")
  public String delete(@RequestParam Integer id, RedirectAttributes redirectAttributes) {
    Boolean deleted = bookService.delete(id);
    redirectAttributes.addFlashAttribute("message",
        deleted ? "削除しました。" : "指定されたIDの書籍は存在しません。");
    return "redirect:/books";
  }
}
