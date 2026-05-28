package com.msedcl.training.main.service;

import com.msedcl.training.main.entity.Member;

public interface MemberService {
	public  Member getMember(int memberId);
	public boolean addNewMember(String name, String memberType);
}
