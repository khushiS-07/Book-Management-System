package com.example.book_liberary_management.service;

import java.util.List;

import com.example.book_liberary_management.model.Book;

public interface BookService {
	
	public List<Book> getBookInfo();
	
	public Book addBook(Book book);
	
	public Boolean deleteBookById(Long bookId);
	
	public Book updateBook(Long bookId, Book updatedBook);
	
	public Book getBookById(Long bookId);
	
	public List<Book> getBooksByCategory(String category);
	
	public Long getTotalBooksCount();
	
	public List<Book> getAvailableBooks();

	public List<Book> getSortedBooks(String field);
	
}
