package com.tugbaaydin.service;

import java.util.List;
import java.util.Optional;

import com.tugbaaydin.entities.Book;

public interface ILibraryService {
	Book saveBook(Book book);
	List<Book> getAllBooks();
	Optional<Book> getBookById(Long id);
	Book updateBook(Long id,Book updateBook);
	void deleteBook(Long id);
}
