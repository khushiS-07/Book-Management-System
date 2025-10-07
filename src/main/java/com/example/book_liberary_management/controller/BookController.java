package com.example.book_liberary_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_liberary_management.model.Book;
import com.example.book_liberary_management.service.BookService;

@RestController
@RequestMapping("api/books")
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	
	@GetMapping("/view-books")
	public ResponseEntity<List<Book>> getBookInfo(){
		List<Book> viewBooks = bookService.getBookInfo();
		return ResponseEntity.ok().body(viewBooks);
	}
	
	
	@PostMapping("/add-books")
	public ResponseEntity<Book> addBook(@RequestBody Book book){
		Book addedBooks = bookService.addBook(book);
		return ResponseEntity.accepted().body(addedBooks);
	}
	
	
	@DeleteMapping("/d/{id}")
	public ResponseEntity<Boolean> deleteBookById(@PathVariable("id") Long bookId){
		Boolean removeBook = bookService.deleteBookById(bookId);
		return ResponseEntity.ok().body(removeBook);
	}
	
	
	@PutMapping("/u/{id}")
	public ResponseEntity<Book> updatedBook(@PathVariable("id") Long bookId, @RequestBody Book updatedBook){
		Book updated = bookService.updateBook(bookId, updatedBook);
		return ResponseEntity.ok().body(updated);
	}
	
	
	@GetMapping("/get-book-by-id/{id}")
	public ResponseEntity<Book> viewBookById(@PathVariable("id") Long bookId){
		Book bookById = bookService.getBookById(bookId);
		return ResponseEntity.ok().body(bookById);
	}
	
	
	@GetMapping("/get-books-category/{category}")
	public ResponseEntity<List<Book>> viewBooksByCategory(@PathVariable("category") String category){
		List<Book> bookByCat = bookService.getBooksByCategory(category);
		return ResponseEntity.ok().body(bookByCat);
	}
	
	
	@GetMapping("/total-books")
	public ResponseEntity<Long> totalBooksCount(){
		Long count = bookService.getTotalBooksCount();
		return ResponseEntity.ok().body(count);
	}
	
	
	@GetMapping("/available-books")
	public ResponseEntity<List<Book>> booksAvailty(){
		List<Book> avaiBooks = bookService.getAvailableBooks();
		return ResponseEntity.ok().body(avaiBooks);
	}
	
	
	@GetMapping("/sort")
	public ResponseEntity<List<Book>> sortBooks(@RequestParam String by){
		List<Book> sorted = bookService.getSortedBooks(by);
		return ResponseEntity.ok().body(sorted);
	}
	
	
	
	
	
}
