package com.wip.bookwebflux.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wip.bookwebflux.dto.BookDto;
import com.wip.bookwebflux.service.BookService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private BookService service;
	
	@PostMapping("/addBook")
	public Mono<BookDto> saveBook(@RequestBody BookDto dto) {

		return service.saveBook(dto);
	}

	@GetMapping("/getAllBooks")
	public Flux<BookDto> getAllBooks() {

		return service.getAllBooks();
	}

	@GetMapping("/getBookById/{id}")
	public Mono<BookDto> getBookById(@PathVariable Integer id) {

		return service.getBookById(id);
	}

	@PutMapping("/updateBook/{id}")
	public Mono<BookDto> updateBook(@PathVariable Integer id,
			@RequestBody BookDto dto) {

		return service.updateBook(id, dto);
	}

	@DeleteMapping("/deleteBook/{id}")
	public Mono<Void> deleteBook(@PathVariable Integer id) {

		return service.deleteBook(id);
	}
}