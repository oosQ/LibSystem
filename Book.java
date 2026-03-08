package ProjectItcs214;

import java.util.*;

public class Book {
    // [1] Book attributes
    private String title;
    private String author1;
    private String author2;
    private String publisher;
    private int yearPublication;
    private String isbn;
    private long accessionNum;
    private LibMember issuedTo = null;

    // [2] Default Constructor
    public Book(){
        title="";
        author1="";
        author2="";
        publisher="";
        yearPublication=0;
        isbn="";
        accessionNum=1001;
    }

    // [3] Parameterized constructor
    public Book(String Title, String Author1 , String Author2 , String Publisher , int YearPublication , String Isbn , long AccessionNum){
        if(Isbn.length()==13 && AccessionNum>=1001){
            title=Title;
            author1=Author1;
            author2=Author2;
            publisher=Publisher;
            yearPublication=YearPublication;
            isbn=Isbn ;
            accessionNum=AccessionNum;
        } else {
            System.out.println("Invalid number for ISBN or accessionNum");
        }
    }

    // [4] setter & getter for attributes
    public String getTitle() {
        return title;
    }

    public void setTitle(String Title) {
        title = Title;
    }

    public String getAuthor1() {
        return author1;
    }

    public void setAuthor1(String Author1) {
        author1 = Author1;
    }

    public String getAuthor2() {
        return author2;
    }

    public void setAuthor2(String Author2) {
        author2 = Author2;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String Publisher) {
        publisher = Publisher;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String Isbn) {
        if(Isbn.length()==13) {
            isbn = Isbn;
        } else {
            System.out.println("Invalid ISBN number");
        }
    }

    public int getYearPublication() {
        return yearPublication;
    }

    public void setYearPublication(int YearPublication) {
        yearPublication = YearPublication;
    }

    public long getAccessionNum() {
        return accessionNum;
    }

    public void setAccessionNum(long AccessionNum) {
        if(AccessionNum>=1001)
            accessionNum = AccessionNum;
        else
            System.out.println("Invalid accessionNum");
    }

    public LibMember getIssuedTo() {
        return issuedTo;
    }

    public void setIssuedTo(LibMember issuedTo) {
        this.issuedTo = issuedTo;
    }

    // [5] Override equals method to compare two book objects
    @Override
    public boolean equals(Object BOOK){
        if (this == BOOK) return true;
        if(BOOK==null || getClass() != BOOK.getClass())
            return false;

        Book book = (Book) BOOK;
        return yearPublication == book.yearPublication &&
                accessionNum == book.accessionNum &&
                Objects.equals(title , book.title ) &&
                Objects.equals(author1,book.author1)&&
                Objects.equals(author2,book.author2)&&
                Objects.equals(publisher,book.publisher)&&
                Objects.equals(isbn,book.isbn)&&
                Objects.equals(issuedTo,book.issuedTo);
    }

    // [6] Override toString method to display book information
    @Override
    public String toString() {
	        return "Book information: \n" +
	                "Title: " + title + "\n" +
	                "Author1: " + author1 + "\n" +
	                "Author2: " + author2 + "\n" +
	                "Publisher: " + publisher + "\n" +
	                "Publication year: " + yearPublication + "\n" +
	                "ISBN: " + isbn + "\n" +
	                "Accession Number: " + accessionNum + "\n" +
	                "Issued to: " + issuedTo + "\n";
	    }
}