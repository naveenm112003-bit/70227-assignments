package com.wip.bookwebflux.service;

import com.wip.bookwebflux.dto.BookDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookService {

	Flux<BookDto> getAllBooks();

	Mono<BookDto> getBookById(Integer id);

	Mono<BookDto> saveBook(BookDto dto);

	Mono<BookDto> updateBook(Integer id, BookDto dto);

	Mono<Void> deleteBook(Integer id);
}