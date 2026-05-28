package com.msedcl.training.main.service;

import org.springframework.stereotype.Service;

import com.msedcl.training.main.entity.Book;
import com.msedcl.training.main.repository.BookRepositoryImpl;

@Service
public class BookServiceImpl implements BookService {
	
	BookRepositoryImpl bookRepositoryImpl;
	public BookServiceImpl(BookRepositoryImpl bookRepositoryImpl) {
		super();
		this.bookRepositoryImpl = bookRepositoryImpl;
	}

	@Override
	public boolean addBook(String bookTitle, String bookAuthor) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Book getBook(int bookId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean checkBookAvailability(int bookId) {
		
		return bookRepositoryImpl.checkBookAvailability(bookId);
	}

	@Override
	public boolean checkBookIssuability(int bookId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean setBookAvailability(int bookId, boolean availability) {
		// TODO Auto-generated method stub
		return false;
	}



}
