package com.wip.bookwebflux.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wip.bookwebflux.dto.BookDto;
import com.wip.bookwebflux.entity.Book;
import com.wip.bookwebflux.repository.BookRepository;
import com.wip.bookwebflux.util.BookConverter;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository repository;

	@Override
	public Flux<BookDto> getAllBooks() {

		return repository.findAll()
				.map(BookConverter::entityToDto);
	}

	@Override
	public Mono<BookDto> getBookById(Integer id) {

		return repository.findById(id)
				.map(BookConverter::entityToDto);
	}

	@Override
	public Mono<BookDto> saveBook(BookDto dto) {

		Book book = BookConverter.dtoToEntity(dto);

		return repository.save(book)
				.map(BookConverter::entityToDto);
	}

	@Override
	public Mono<BookDto> updateBook(Integer id, BookDto dto) {

		return repository.findById(id)
				.flatMap(existingBook -> {

					existingBook.setTitle(dto.getTitle());
					existingBook.setAuthor(dto.getAuthor());
					existingBook.setBookYear(dto.getBookYear());

					return repository.save(existingBook);
				})
				.map(BookConverter::entityToDto);
	}

	@Override
	public Mono<Void> deleteBook(Integer id) {

		return repository.deleteById(id);
	}
}