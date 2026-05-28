package com.msedcl.training.main.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.msedcl.training.main.entity.Book;

@Repository
public class BookRepositoryImpl implements BookRepository {
	
	JdbcTemplate jdbcTemplate;
	private static final String CHECK_AVAILABILITY_QUERY= "select bookAvailabilityStatus from Books where bookId = ?";
	private static final String GET_BOOK_QUERY = "SELECT * FROM Books where bookId=?";
	public BookRepositoryImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public boolean addBook(String bookTitle, String bookAuthor) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Book getBook(int bookId) {
		Book searchedBook=jdbcTemplate.queryForObject(GET_BOOK_QUERY, (rs,rowCount) -> new Book(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getBoolean(4),rs.getBoolean(5)), bookId);
		if( searchedBook!= null) {
			System.out.println("BOOK FOUND");
			return searchedBook;
		}
		else 
			return null;
	}

	@Override
	public boolean checkBookAvailability(int bookId) {
		try {
			return jdbcTemplate.queryForObject(CHECK_AVAILABILITY_QUERY, Boolean.class, bookId);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		}
		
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
