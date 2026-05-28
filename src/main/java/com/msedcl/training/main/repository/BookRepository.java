package com.msedcl.training.main.repository;

import com.msedcl.training.main.entity.Book;

public interface BookRepository {
	public boolean addBook(String bookTitle, String bookAuthor);
	public Book getBook(int bookId);
	public boolean checkBookAvailability(int bookId);
	public boolean checkBookIssuability(int bookId);
	public boolean setBookAvailability(int bookId, boolean availability);
}
