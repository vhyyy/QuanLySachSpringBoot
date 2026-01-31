package com.example.demo.service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    
    private List<Book> books = new ArrayList<>();

    
    public BookService() {
        books.add(new Book(1, "Lap Trinh Java", "Nguyen Van A"));
        books.add(new Book(2, "Spring Boot Co Ban", "Tran Van B"));
        books.add(new Book(3, "Spring Boot Nang Cao", "Le Van C"));
        books.add(new Book(4, "Spring Boot Advanced", "Pham Van D"));
        
    }

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Lấy sách theo ID
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Thêm sách mới
    public void addBook(Book book) {
        books.add(book);
    }

    // Cập nhật sách
    public void updateBook(int id, Book bookMoi) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(bookMoi.getTitle());
                book.setAuthor(bookMoi.getAuthor());
                break;
            }
        }
    }

    // Xóa sách
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}