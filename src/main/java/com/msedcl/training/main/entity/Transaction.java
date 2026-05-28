package com.msedcl.training.main.entity;

import java.util.Date;

public class Transaction {
	private int transactionID;
	private int memberId;
	private int bookId;
	private Date bookIssueDate;
	private boolean returned;
	private Date bookReturnDate;
	
	public Transaction() {
		// TODO Auto-generated constructor stub
	}

	public Transaction(int transactionID, int memberId, int bookId, Date bookIssueDate, boolean returned,
			Date bookReturnDate) {
		super();
		this.transactionID = transactionID;
		this.memberId = memberId;
		this.bookId = bookId;
		this.bookIssueDate = bookIssueDate;
		this.returned = returned;
		this.bookReturnDate = bookReturnDate;
	}

	/**
	 * @return the transactionID
	 */
	public int getTransactionID() {
		return transactionID;
	}

	/**
	 * @param transactionID the transactionID to set
	 */
	public void setTransactionID(int transactionID) {
		this.transactionID = transactionID;
	}

	/**
	 * @return the memberId
	 */
	public int getMemberId() {
		return memberId;
	}

	/**
	 * @param memberId the memberId to set
	 */
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	/**
	 * @return the bookId
	 */
	public int getBookId() {
		return bookId;
	}

	/**
	 * @param bookId the bookId to set
	 */
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	/**
	 * @return the bookIssueDate
	 */
	public Date getBookIssueDate() {
		return bookIssueDate;
	}

	/**
	 * @param bookIssueDate the bookIssueDate to set
	 */
	public void setBookIssueDate(Date bookIssueDate) {
		this.bookIssueDate = bookIssueDate;
	}

	/**
	 * @return the returned
	 */
	public boolean isReturned() {
		return returned;
	}

	/**
	 * @param returned the returned to set
	 */
	public void setReturned(boolean returned) {
		this.returned = returned;
	}

	/**
	 * @return the bookReturnDate
	 */
	public Date getBookReturnDate() {
		return bookReturnDate;
	}

	/**
	 * @param bookReturnDate the bookReturnDate to set
	 */
	public void setBookReturnDate(Date bookReturnDate) {
		this.bookReturnDate = bookReturnDate;
	}

	@Override
	public String toString() {
		return "Transaction [transactionID=" + transactionID + ", memberId=" + memberId + ", bookId=" + bookId
				+ ", bookIssueDate=" + bookIssueDate + ", returned=" + returned + ", bookReturnDate=" + bookReturnDate
				+ "]";
	}
	
}
