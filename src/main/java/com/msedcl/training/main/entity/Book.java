package com.msedcl.training.main.entity;

public class Book {
	private int bookId ;
	private String	bookTitle;
	private String bookAuthor;
	private boolean Issuable;
	private boolean Available;
	
	public Book() {
		// TODO Auto-generated constructor stub
	}

	public Book(int bookId, String bookTitle, String bookAuthor, boolean issuable, boolean available) {
		super();
		this.bookId = bookId;
		this.bookTitle = bookTitle;
		this.bookAuthor = bookAuthor;
		Issuable = issuable;
		Available = available;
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
	 * @return the bookTitle
	 */
	public String getBookTitle() {
		return bookTitle;
	}

	/**
	 * @param bookTitle the bookTitle to set
	 */
	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	/**
	 * @return the bookAuthor
	 */
	public String getBookAuthor() {
		return bookAuthor;
	}

	/**
	 * @param bookAuthor the bookAuthor to set
	 */
	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	/**
	 * @return the issuable
	 */
	public boolean isIssuable() {
		return Issuable;
	}

	/**
	 * @param issuable the issuable to set
	 */
	public void setIssuable(boolean issuable) {
		Issuable = issuable;
	}

	/**
	 * @return the available
	 */
	public boolean isAvailable() {
		return Available;
	}

	/**
	 * @param available the available to set
	 */
	public void setAvailable(boolean available) {
		Available = available;
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bookTitle=" + bookTitle + ", bookAuthor=" + bookAuthor + ", Issuable="
				+ Issuable + ", Available=" + Available + "]";
	}
	

	
}
