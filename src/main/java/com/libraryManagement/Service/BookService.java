package com.libraryManagement.Service;


import com.libraryManagement.Entity.Book;
import com.libraryManagement.Repositiory.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public String addBook(Book book) {
        bookRepository.save(book);
        return "Book Added Successfully";
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }


    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(keyword, keyword, keyword);
    }

    public String updateBook(Long id, Book updatedBook) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return "Book Not Found";
        }
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setGenre(updatedBook.getGenre());
        book.setIsbn(updatedBook.getIsbn());
        book.setDescription(updatedBook.getDescription());
        book.setPublisher(updatedBook.getPublisher());
        book.setPublicationDate(updatedBook.getPublicationDate());
        book.setQuantity(updatedBook.getQuantity());
        book.setAvailable(updatedBook.isAvailable());
        bookRepository.save(book);
        return "Book Updated Successfully";
    }

    public String deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return "Book Not Found";
        }
        bookRepository.delete(book);
        return "Book Deleted Successfully";
    }
}
