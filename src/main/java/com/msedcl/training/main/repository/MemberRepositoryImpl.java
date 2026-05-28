package com.msedcl.training.main.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.msedcl.training.main.entity.Member;

@Repository
public class MemberRepositoryImpl implements MemberRepository {
	
	JdbcTemplate jdbcTemplate;
	private static final String SELECT_MEMBER_QUERY = "SELECT * FROM members where memberId =?";
	private static final String INSERT_MEMBER_QUERY = "INSERT INTO members(memberName, memberType) VALUES (?,?)";
	
	public MemberRepositoryImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Member getMember(int memberId) {

		RowMapper<Member> memberRowMapper = (rs, rowCount) -> new Member(rs.getInt(1), rs.getString(2), rs.getString(3)); 
	try {
		Member newMember= jdbcTemplate.queryForObject(SELECT_MEMBER_QUERY, memberRowMapper, memberId);
		return newMember;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}	
	}

	@Override
	public boolean addNewMember(String name, String memberType) {
		
		int rowsAffected = jdbcTemplate.update(INSERT_MEMBER_QUERY, name,memberType);
		if(rowsAffected >0)
			return true;
		else
			return false;
	}

}
