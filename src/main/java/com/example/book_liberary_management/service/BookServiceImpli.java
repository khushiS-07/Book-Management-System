package com.example.book_liberary_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.book_liberary_management.model.Book;
import com.example.book_liberary_management.repo.BookRepository;

@Service
public class BookServiceImpli implements BookService{
	
	@Autowired
	private BookRepository bookRepo;

	@Override
	public List<Book> getBookInfo() {
		// TODO Auto-generated method stub
		return bookRepo.findAll();
	}

	@Override
	public Book addBook(Book book) {
		// TODO Auto-generated method stub
		return bookRepo.save(book);
	}

	@Override
	public Boolean deleteBookById(Long bookId) {
		// TODO Auto-generated method stub
		if(bookRepo.existsById(bookId)) {
			bookRepo.deleteById(bookId);
			return true;
		}
		return false;
	}

	@Override
	public Book updateBook(Long bookId, Book updatedBook) {
		// TODO Auto-generated method stub
		Book availableBooks = bookRepo.findById(bookId)
				.orElseThrow(() -> new RuntimeException
						("Book is not available by this id : " + bookId));
		
		availableBooks.setBookName(updatedBook.getBookName());
		availableBooks.setIssueDate(updatedBook.getIssueDate());
		availableBooks.setBorrowerName(updatedBook.getBorrowerName());
		availableBooks.setAuthorName(updatedBook.getAuthorName());
		availableBooks.setPrice(updatedBook.getPrice());
		availableBooks.setCategory(updatedBook.getCategory());
		availableBooks.setAvailable(updatedBook.getAvailable());
		
		return bookRepo.save(availableBooks);
	}
	

	@Override
	public Book getBookById(Long bookId) {
		// TODO Auto-generated method stub
		return bookRepo.findById(bookId)
				.orElseThrow(() -> new RuntimeException
						("Book is not available by this id : " + bookId));
	}

	@Override
	public List<Book> getBooksByCategory(String category) {
		// TODO Auto-generated method stub
		return bookRepo.findByCategory(category);
	}

	@Override
	public Long getTotalBooksCount() {
		// TODO Auto-generated method stub
		return bookRepo.count();
	}

	@Override
	public List<Book> getAvailableBooks() {
		// TODO Auto-generated method stub
		return bookRepo.findByAvailableTrue();
	}

	@Override
	public List<Book> getSortedBooks(String field) {
		// TODO Auto-generated method stub
		return bookRepo.findAll(Sort.by(field));
	}

	
}
