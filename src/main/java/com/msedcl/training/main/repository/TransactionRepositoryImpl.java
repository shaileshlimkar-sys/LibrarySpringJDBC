package com.msedcl.training.main.repository;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TransactionRepositoryImpl implements TransactionRepository {
	JdbcTemplate jdbcTemplate;
	private static final String ISSUE_BOOK_QUERY= "INSERT INTO Transactions(memberId, bookId, bookIssueDate, bokReturnStatus) values (?,?,?,?)";
	private static final String RETURN_BOOK_QUERY= "UPDATE Transactions set bokReturnStatus = ?, bookReturnDate= ? where bookId=?";
	@Override
	public boolean issueBook(int memberId, int bookId) {
		
		LocalDate curDate= LocalDate.now();
		int rowsAffected= jdbcTemplate.update(ISSUE_BOOK_QUERY, memberId,bookId,curDate,0);
		if(rowsAffected >0)
			return true;
		else
			return false;
	}

	@Override
	public boolean returnBook(int bookId) {
		// TODO Auto-generated method stub
		return false;
	}

	public TransactionRepositoryImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}
	

}
