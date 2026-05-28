package com.msedcl.training.main.entity;

public class Member {
	private int memberId;
	private String memberName;
	private String memberType;
	
	public Member() {
		// TODO Auto-generated constructor stub
	}

	public Member(int memberId, String memberName, String memberType) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
		this.memberType = memberType;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public String getMemberType() {
		return memberType;
	}

	public void setMemberType(String memberType) {
		this.memberType = memberType;
	}

	@Override
	public String toString() {
		return "Member [memberId=" + memberId + ", memberName=" + memberName + ", memberType=" + memberType + "]";
	}
	
}
