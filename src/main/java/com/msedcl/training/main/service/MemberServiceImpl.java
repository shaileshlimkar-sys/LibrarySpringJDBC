package com.msedcl.training.main.service;

import org.springframework.stereotype.Service;

import com.msedcl.training.main.entity.Member;
import com.msedcl.training.main.repository.MemberRepositoryImpl;

@Service
public class MemberServiceImpl implements MemberService {
	
	public MemberRepositoryImpl memberRepositoryImpl;
	@Override
	public Member getMember(int memberId) {
		// TODO Auto-generated method stub
		return memberRepositoryImpl.getMember(memberId);
	}

	@Override
	public boolean addNewMember(String name, String memberType) {
		// TODO Auto-generated method stub
		return memberRepositoryImpl.addNewMember(name, memberType);
	}

	public MemberServiceImpl(MemberRepositoryImpl memberRepositoryImpl) {
		super();
		this.memberRepositoryImpl = memberRepositoryImpl;
	}
	
}
