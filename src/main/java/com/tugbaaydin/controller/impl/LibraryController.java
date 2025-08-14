package com.tugbaaydin.controller.impl;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tugbaaydin.controller.ILibraryController;
import com.tugbaaydin.entities.Book;
import com.tugbaaydin.service.ILibraryService;

@RestController
@RequestMapping("/rest/api/books")
public class LibraryController implements ILibraryController {
		@Autowired
		private ILibraryService libraryService;
		@PostMapping(path="/save")
		public Book saveBook(@RequestBody Book book) {return libraryService.saveBook(book);}
		@GetMapping(path = "/list")
		public List<Book> getAllBooks(){return libraryService.getAllBooks();}
		@GetMapping(path = "/list/{id}")
		public Optional<Book> getBookById(@PathVariable Long id){return libraryService.getBookById(id);}
		@PutMapping(path = "/update/{id}")
		public Book updateBook(@PathVariable Long id, @RequestBody Book updatedBook) {return libraryService.updateBook(id, updatedBook);}
		@DeleteMapping(path = "/delete/{id}")
		public void deleteBook(@PathVariable Long id) {libraryService.deleteBook(id);}
}
