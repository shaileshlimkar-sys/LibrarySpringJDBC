package com.msedcl.training.main.repository;

import com.msedcl.training.main.entity.Member;

public interface MemberRepository {
	public  Member getMember(int memberId);
	public boolean addNewMember(String name, String memberType);
}
