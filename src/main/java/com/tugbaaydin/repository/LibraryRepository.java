package com.tugbaaydin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tugbaaydin.entities.Book;
@Repository
public interface LibraryRepository extends JpaRepository<Book, Long> {

}
