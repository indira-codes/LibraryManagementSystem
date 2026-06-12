
package model;

public class Book {
    private int bookId;
    private String title;
    private String authorName;
    private boolean isIssued;

    // constructor
        public  Book(int bookId,String title,String authorName){
        this.bookId = bookId;
        this.title = title;
        this.authorName = authorName;
        this.isIssued = false; //New book is available by default
    }


    // getters to read title,authorname,bookid.issued or not
    public int  getBookId(){
        return bookId;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthorName(){
        return authorName;
    }

    public boolean getIsIssued(){
        return isIssued;
    }

    // setters
    public  void setTitle( String title){
        this.title = title;
    }
    public void setAuthorName(String authorName){
        this.authorName = authorName;
    }

    public void setIsIssued(boolean issued){
        this.isIssued = issued;
    }

    // display book details
    @Override
    public String toString(){
        return "Book ID: " + bookId +
        "\nTitle: " + title +
        "\nAuthor: " + authorName +
        "\nIssued: " + isIssued;
    }
}