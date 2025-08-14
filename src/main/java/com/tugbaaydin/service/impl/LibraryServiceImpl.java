package com.tugbaaydin.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tugbaaydin.entities.Book;
import com.tugbaaydin.repository.LibraryRepository;
import com.tugbaaydin.service.ILibraryService;
@Service
public class LibraryServiceImpl implements ILibraryService {
	
	@Autowired
	private LibraryRepository libraryRepository;
	
	@Override
	public Book saveBook(Book book) {
		return libraryRepository.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
	
		return libraryRepository.findAll();
	}

	@Override
	public Optional<Book> getBookById(Long id) {
		return libraryRepository.findById(id);
	}

	@Override
	public Book updateBook(Long id, Book updateBook) {
		Optional<Book> optionalBook = libraryRepository.findById(id);
		if(optionalBook.isPresent()) {
			Book book = optionalBook.get();
			book.setTitle(updateBook.getTitle());
			book.setAuthor(updateBook.getAuthor());
			book.setYear(updateBook.getYear());
			book.setIsbn(updateBook.getIsbn());
			return libraryRepository.save(book);
		}else {
			return null;
		}
		
	}

	@Override
	public void deleteBook(Long id) {
		libraryRepository.deleteById(id);
	}

}
