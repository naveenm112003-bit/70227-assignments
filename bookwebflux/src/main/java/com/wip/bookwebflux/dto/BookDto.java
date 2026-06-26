package com.wip.bookwebflux.dto;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class BookDto {

	private Integer id;

	private String title;

	private String author;

	private Integer bookYear;

	public BookDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BookDto(Integer id, String title, String author, Integer bookYear) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.bookYear = bookYear;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Integer getBookYear() {
		return bookYear;
	}

	public void setBookYear(Integer bookYear) {
		this.bookYear = bookYear;
	}

	@Override
	public String toString() {
		return "BookDto [id=" + id + ", title=" + title + ", author=" + author + ", year=" + bookYear + "]";
	}
	
	
}