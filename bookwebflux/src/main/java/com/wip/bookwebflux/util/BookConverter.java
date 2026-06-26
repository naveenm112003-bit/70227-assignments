package com.wip.bookwebflux.util;

import com.wip.bookwebflux.dto.BookDto;
import com.wip.bookwebflux.entity.Book;

public class BookConverter {

	public static Book dtoToEntity(BookDto dto) {

		Book book = new Book();

		book.setId(dto.getId());
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setBookYear(dto.getBookYear());

		return book;
	}

	public static BookDto entityToDto(Book book) {

		BookDto dto = new BookDto();

		dto.setId(book.getId());
		dto.setTitle(book.getTitle());
		dto.setAuthor(book.getAuthor());
		dto.setBookYear(book.getBookYear());

		return dto;
	}
}