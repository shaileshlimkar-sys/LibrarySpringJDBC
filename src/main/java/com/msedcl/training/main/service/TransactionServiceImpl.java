package com.msedcl.training.main.service;

import org.springframework.stereotype.Service;

import com.msedcl.training.main.entity.Book;
import com.msedcl.training.main.entity.Member;
import com.msedcl.training.main.repository.BookRepositoryImpl;
import com.msedcl.training.main.repository.MemberRepositoryImpl;
import com.msedcl.training.main.repository.MemberTypeRepositoryImpl;
import com.msedcl.training.main.repository.TransactionRepositoryImpl;

@Service
public class TransactionServiceImpl implements TransactionService {
	TransactionRepositoryImpl transactionRepositoryImpl;
	BookRepositoryImpl bookRepositoryImpl;
	MemberRepositoryImpl memberRepositoryImpl;
	MemberTypeRepositoryImpl memberTypeRepositoryImpl;
	@Override
	public boolean issueBook(int memberId, int bookId) {
		
		if(memberRepositoryImpl.getMember(memberId)!= null ) {   ////////Check if memberID is correct
			Book searchBook=bookRepositoryImpl.getBook(bookId);
			if(searchBook != null) {      ////////Check if BookID is correct
				if(searchBook.isIssuable()) {			////////Check if Book is Issuable
					if(searchBook.isAvailable()) {		////////Check if Book is available
						bookRepositoryImpl.setBookAvailability(bookId, false);
						return transactionRepositoryImpl.issueBook(memberId, bookId);
					}
					else {
						System.out.println("BOOK IS NOT AVAILABLE ");
						return false;
					}
				}
				else {
					System.out.println("BOOK IS NOT ISSUABLE ");
					return false;
				}
				
			}
			else {
				System.out.println("BOOK ID IS WRONG");
				return  false;
			}
			
		}
		else {
			System.out.println("MEMBER ID IS WRONG");
			return  false;
		}
		
	}
	
	public TransactionServiceImpl(TransactionRepositoryImpl transactionRepositoryImpl, BookRepositoryImpl bookRepositoryImpl, MemberRepositoryImpl memberRepositoryImpl, MemberTypeRepositoryImpl memberTypeRepositoryImpl) {
		
		super();
		this.bookRepositoryImpl= bookRepositoryImpl;
		this.transactionRepositoryImpl = transactionRepositoryImpl;
		this.memberTypeRepositoryImpl= memberTypeRepositoryImpl;
		this.memberRepositoryImpl = memberRepositoryImpl;
	}
	
}
