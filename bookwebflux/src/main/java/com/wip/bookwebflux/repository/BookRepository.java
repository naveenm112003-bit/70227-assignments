package com.wip.bookwebflux.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.wip.bookwebflux.entity.Book;

@Repository
public interface BookRepository extends ReactiveCrudRepository<Book, Integer> {

}