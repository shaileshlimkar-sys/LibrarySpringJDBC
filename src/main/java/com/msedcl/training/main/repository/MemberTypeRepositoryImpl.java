package com.msedcl.training.main.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MemberTypeRepositoryImpl implements MemberTypeRepository {

	JdbcTemplate jdbcTemplate;
	private static final String SELECT_ALLOWED_BOOKS_QUERY = "SELECT booksAllowed FROM Transactions where memberType=?";
	
	public MemberTypeRepositoryImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}


	@Override
	public int getAllowedBooks(String memberType) {
		int allowedBooks=jdbcTemplate.queryForObject(SELECT_ALLOWED_BOOKS_QUERY, Integer.class, memberType);
		return allowedBooks;
		
	}

}
