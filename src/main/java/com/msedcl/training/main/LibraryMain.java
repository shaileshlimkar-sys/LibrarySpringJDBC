package com.msedcl.training.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.training.main.config.AppConfig;
import com.msedcl.training.main.entity.Member;
import com.msedcl.training.main.service.MemberServiceImpl;
import com.msedcl.training.main.service.TransactionServiceImpl;

public class LibraryMain {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext applicationContext = 
				new AnnotationConfigApplicationContext(AppConfig.class);
		MemberServiceImpl memberServiceImpl=applicationContext.getBean(MemberServiceImpl.class);
		TransactionServiceImpl transactionServiceImpl = applicationContext.getBean(TransactionServiceImpl.class);

		Scanner scanner = new Scanner(System.in);
		String continueChoice;
		do {
			System.out.println("ENTER YOUR CHOICE");
			System.out.println("1. ADD MEMBER");
			System.out.println("2. SHOW MEMBER");
			System.out.println("3. ISSUE BOOK");
			int choice = scanner.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Enter Member Name");
				scanner.nextLine();
				String memberName= scanner.nextLine();
				System.out.println("Enter Member type (STUDENT/ FACULTY)");
//				scanner.next();
				String memberType= scanner.next();
				if (memberServiceImpl.addNewMember(memberName, memberType))
					System.out.println("MEMBER Added");
				else
					System.out.println("WRONG DETAILS");
				
				break;
			case 2:
				System.out.println("Enter Member ID");
				int memberId=scanner.nextInt();
				Member foundMember= memberServiceImpl.getMember(memberId);
				if(foundMember!= null)
					System.out.println(foundMember);
				else
					System.out.println("WRONG MEMBER ID");
				break;
			case 3:
				System.out.println("ENTER MEMBER ID");
				int memberIdTransaction = scanner.nextInt();
				System.out.println("ENTER BOOK ID");
				int bookIdTransaction = scanner.nextInt();
				if(	transactionServiceImpl.issueBook(memberIdTransaction, bookIdTransaction))
					System.out.println("BOOK ISSUED to "+ memberIdTransaction);
				else 
					System.out.println("BOOK NOT ISSUED");
				break;
			default:
				break;
			}
			System.out.println("DO YOU WANT TO CONTINUE? ");
			continueChoice= scanner.next();
		}while(continueChoice.equalsIgnoreCase("YES"));
		
		scanner.close();
		applicationContext.close();
		
		

	}

}
