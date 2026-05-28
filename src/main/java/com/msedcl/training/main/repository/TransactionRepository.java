package com.msedcl.training.main.repository;

public interface TransactionRepository {
	public boolean issueBook(int memberId, int bookId);
	public boolean returnBook(int bookId);
}
