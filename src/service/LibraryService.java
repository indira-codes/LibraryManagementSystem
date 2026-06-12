package service;

import java.util.ArrayList;


import model.Book;
import model.FacultyMember;
import model.Person;
import model.StudentMember;

public class LibraryService {
    
    private ArrayList<Book> books;
    private ArrayList<Person> members = new ArrayList<>();

    public LibraryService(){
        books = new ArrayList<>();
    }

    public void addBook(int bookId, String title, String authorName){
        // check if book ID already exists
        for(Book book : books){
            if(book.getBookId() == bookId){
                System.out.println("Book with this ID already exists!");
                return;
            }
        }

        // create new book object
        Book newBook = new Book(bookId, title, authorName);

        // Add book to ArrayList
        books.add(newBook);

        System.out.println("Book added successfully!");
    }

    // register member
    public void registerMember(int id, String name, String memberType){
        for(Person member : members){
            if(member.getId() == id){
                System.out.println("Member with this id already exist!");
                return;
            }
        }
        if(memberType.equalsIgnoreCase("student")){
            // create student object and store in arraylist
            StudentMember newStudent = new StudentMember(id, name);
            members.add(newStudent);
            System.out.println("New Student registered successfully");
        }
        // faculty object
        else if(memberType.equalsIgnoreCase("faculty")){
            // create student object and store in arraylist
            FacultyMember newFaculty = new FacultyMember(id, name);
            members.add(newFaculty);
            System.out.println("New Faculty Member registered successfully");
        }
        else {
            System.out.println("Invalid member type");
        }

    }

    // Search Book
    public Book searchBook(int bookId){
        for(Book book : books){
            if(book.getBookId() == bookId){
                return book;
            } 
        }
        return null;
    }
    // search member
    public Person searchMember(int memberId){
        for(Person member : members){
            if(member.getId() == memberId){
                return member;
            }
        }

        return null;
    }

    // IssueBook
    public void  issueBook(int memberId, int bookId){
        Person member = searchMember(memberId);
        if(member == null){
            System.out.println("Member not found!");
            return;
        }

        // Check if book exists
        Book book = searchBook(bookId);
        if(book == null){
            System.out.println("Book not found!");
            return;
        }

        // Check if book is already issued
        if(book.getIsIssued()){
            System.out.println("Book is already issued!");
            return;
        }

        // Issue the book
        book.setIsIssued(true);

        System.out.println("Book issued successfully to " + member.getName());

    }

    // Return book
    public void returnBook(int bookId, int memberId){
        // search book
        Book book = searchBook(bookId);
        // check if book exists
        if(book == null){
            System.out.println("Book not found!");
            return;
        }

        // check if book is actually issued
        if(!book.getIsIssued()){
            System.out.println("This book is not issued!");
            return;
        }
        // return the book
        book.setIsIssued(false);
        System.out.println("Book returned successfully!");
    }

    // view All Book
    public void viewAllBooks(){
        if(books.isEmpty()){
            System.out.println("No books available in library.");
        }
        for(Book book : books){
            System.out.println(book);
            
        }
    }

    // view available books
    public void viewAvailableBooks(){
        boolean found = false;

        for(Book book : books){
            if(!book.getIsIssued()){
                System.out.println(book);
                found = true;
            }
        }

        if(!found){
            System.out.println("No available books.");
        }
    }

    // view all members
    public void viewAllMembers(){
        
        if(members == null || members.isEmpty()){
            System.out.println("No members found!");
            return;
        }
        for(Person member : members){
            System.out.println(member);
        }
    }

}
