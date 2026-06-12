package main;


import java.util.Scanner;

import model.Book;
import service.LibraryService;


public class LibraryManagementSystem {

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        while(true){
            System.out.println("\n=== LIBRARY MENU ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View All Books");
            System.out.println("7. View Available Books");
            System.out.println("8. View all members");
            System.out.println("9. Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                // add book logic
                System.out.println("Enter Book Id: ");
                int bookId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Book Name: ");
                String title = sc.nextLine();

                System.out.println("Enter Author Name: ");
                String authorName = sc.nextLine();
                service.addBook( bookId,  title,  authorName);
                break;


                case 2:
                // register member
                System.out.println("Enter your Id for register: ");
                int memberId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Your Name: ");
                String  name = sc.nextLine();

                System.out.println("Enter your type: student/faculty");
                String memberType = sc.nextLine();

                service.registerMember(memberId, name, memberType);

                break;

                case 3:
                // search book
                System.out.println("Enter book id to search:");
                int searchBookId = sc.nextInt();

                Book book = service.searchBook(searchBookId);

                if(book == null){
                    System.out.println("Book not found!");
                    } else {
                        System.out.println("Book found:");
                        System.out.println(book);
                    }
                    break;

                case 4:
                // issue book
                System.out.println("Enter your id for issue book: ");
                int issueMemberId = sc.nextInt();
                
                System.out.println("Enter book id: ");
                int issueBookId = sc.nextInt();

                service.issueBook(issueMemberId, issueBookId);
                break;

                case 5:
                // return book
                System.out.println("Enter your member id to return book:");
                int returnMemberId = sc.nextInt();

                System.out.println("Enter book id to return:");
                int returnBookId = sc.nextInt();

                service.returnBook(returnBookId, returnMemberId);
                break;


                case 6:
                // view all books
                service.viewAllBooks();
                break;

                case 7:
                // view all available books
                service.viewAvailableBooks();
                break;

                case 8:
                // view all members
                service.viewAllMembers();
                break;

                case 9:
                System.out.println("Thank you for using Library Management System!");
                sc.close();
                return;

                case 10:
                System.out.println("Invalid choice ! Please enter a number between 1 and 9.");
                break;
            } 
        }
    }
    
}
