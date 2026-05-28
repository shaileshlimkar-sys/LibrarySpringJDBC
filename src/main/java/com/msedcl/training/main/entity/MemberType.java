package com.msedcl.training.main.entity;

public class MemberType {
	private String memberType;
	private int booksAllowed;
	
	public MemberType() {
		// TODO Auto-generated constructor stub
	}

	public MemberType(String memberType, int booksAllowed) {
		super();
		this.memberType = memberType;
		this.booksAllowed = booksAllowed;
	}

	public String getMemberType() {
		return memberType;
	}

	public void setMemberType(String memberType) {
		this.memberType = memberType;
	}

	public int getBooksAllowed() {
		return booksAllowed;
	}

	public void setBooksAllowed(int booksAllowed) {
		this.booksAllowed = booksAllowed;
	}

	@Override
	public String toString() {
		return "MemberType [memberType=" + memberType + ", booksAllowed=" + booksAllowed + "]";
	}
	
}
