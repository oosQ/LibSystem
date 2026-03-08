package ProjectItcs214;

import java.util.*;

public class LibMember {
    // [1] Library member attributes
    private String firstname;
    private String lastname;
    private char gender;
    private long cprnum;
    private String telenum;
    Book[] booksIssued;
    int numBooksIssued;

    // [2] Default constructor
    public LibMember() {
        firstname = null;
        lastname = null;
        gender = ' ';
        cprnum = 0;
        telenum = null;
        numBooksIssued = 0;
        booksIssued = new Book[10];
    }

    // [3] Parameterized constructor
    public LibMember(String firstname, String lastname, char gender, long cprnum, String telenum) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
        this.cprnum = cprnum;
        this.telenum = telenum;
        numBooksIssued = 0;
        booksIssued = new Book[10];
    }

    // [4] Getters and setters for the attributes
    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public long getCprnum() {
        return cprnum;
    }

    public void setCprnum(long cprnum) {
        this.cprnum = cprnum;
    }

    public String getTelenum() {
        return telenum;
    }

    public void setTelenum(String telenum) {
        this.telenum = telenum;
    }

    public Book[] getBooksIssued() {
        return booksIssued;
    }

    public void setBooksIssued(Book[] booksIssued) {
        this.booksIssued = booksIssued;
    }

    public int getNumBooksIssued() {
        return numBooksIssued;
    }

    public void setNumBooksIssued(int numBooksIssued) {
        this.numBooksIssued = numBooksIssued;
    }

    // [5] Override equals method to compare two library member objects
    @Override
    public boolean equals(Object BOOK) {
        if (BOOK == null || getClass() != BOOK.getClass())
            return false;
        LibMember libMember = (LibMember) BOOK;
        return gender == libMember.gender && numBooksIssued == libMember.numBooksIssued &&
                cprnum == libMember.cprnum && Objects.equals(firstname, libMember.firstname) &&
                Objects.equals(lastname, libMember.lastname) &&
                Objects.equals(telenum, libMember.telenum) &&
                Arrays.equals(booksIssued, libMember.booksIssued);
    }

    // [6] Override toString method to display library member information
    @Override
    public String toString() {
        return "Member information:\n" +
                "First name: " + firstname + "\n" +
                "Last name: " + lastname + "\n" +
                "CPR: " + cprnum + "\n" +
                "Gender: " + gender + "\n" +
                "Telephone number: " + telenum + "\n" +
                "Number of books issued: " + numBooksIssued + "\n" +
                "Books issued: " + Arrays.toString(booksIssued) + "\n";
    }
}
