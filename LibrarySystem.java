package ProjectItcs214;

import java.util.*;
public class LibrarySystem {
    // [1] Library system attributes
    private LinkedList<Book> booksList;
    private LinkedList<LibMember> membersList;
    private int booksListSize;
    private int membersListSize;

    // [2] Constructor for objects of class LibrarySystem
    public LibrarySystem()
    {
        booksList = new LinkedList<>();
        membersList = new LinkedList<>();
        booksListSize = 0;
        membersListSize = 0;
    }

    // [3] Add a new book to the list
    public boolean addBook(Book newBook){
        if(isEmptyBooksList()){
            booksList.addLast(newBook);
            booksListSize = booksList.size();
            System.out.println("New book added!");
            return true;
        }else {
            if(searchBook(newBook.getAccessionNum())==-1){
                booksList.addLast(newBook);
                booksListSize = booksList.size();
                System.out.println("New book added!");
                return true;
            }
            else{
                System.out.println("This book already exists.");
                return false;
            }
        }
    }

    // [4] Delete a book from the list if not issued by member
    public boolean deleteBook(long accessionNumber){
        if(isEmptyBooksList()){
            System.out.println("The book list is empty");
            return false;
        }else{
            int bookPosition = searchBook(accessionNumber);
            if(bookPosition!=-1){
                if(booksList.get(bookPosition).getIssuedTo() == null){
                    booksList.remove(bookPosition);
                    booksListSize = booksList.size();
                    System.out.println("Book removed from list");
                    return true;
                }else{
                    System.out.println("The book is issued by a member");
                    return false;
                }
            }else{
                System.out.println("This book does not exist in the list.");
                return false;
            }
        }
    }

    // [5] Add a new member to the list
    public boolean addMember(LibMember newMember){
        if(isEmptyMembersList()){
            membersList.addLast(newMember);
            membersListSize = membersList.size();
            System.out.println("New member added!");
            return true;
        }else {
            if(searchMember(newMember.getCprnum())==-1){
                membersList.addLast(newMember);
                membersListSize = membersList.size();
                System.out.println("New member added!");
                return true;
            }else{
                System.out.println("This member already exists");
                return false;
            }
        }
    }

    // [6] Remove a member from the list if member does not have a book issued
    public boolean deleteMember(long cpr){
        if(isEmptyMembersList()){
            System.out.println("The member list is empty");
            return false;
        }else{
            int memberPosition = searchMember(cpr);
            if(memberPosition!=-1){
                if(membersList.get(memberPosition).getNumBooksIssued() == 0){
                    membersList.remove(memberPosition);
                    membersListSize = membersList.size();
                    System.out.println("Member removed from the list");
                    return true;
                }else{
                    System.out.println("Member has some books issued");
                    return false;
                }
            }else{
                System.out.println("Member does not exist in the list.");
                return false;
            }
        }
    }

    // [7] Search and return book position in the list if empty -1 is returned
    public int searchBook(long accessionNumber){
        if(isEmptyBooksList()){
            return -1;
        }else{
            for (int counter = 0; counter < booksListSize; counter++){
                if(booksList.get(counter).getAccessionNum() == accessionNumber){
                    return counter;
                }
            }
            return -1;
        }
    }

    // [8] Search and return member position in the list if empty -1 is returned
    public int searchMember(long cpr){
        if(isEmptyMembersList()){
            return -1;
        }else{
            for (int counter = 0; counter < membersListSize; counter++){
                if(membersList.get(counter).getCprnum() == cpr){
                    return counter;
                }
            }
            return -1;
        }
    }

    // [9] Check if the book list is empty
    public boolean isEmptyBooksList(){
        return booksListSize == 0;
    }

    // [10] Check if the member list is empty
    public boolean isEmptyMembersList(){
        return membersListSize == 0;
    }

    // [11] Returns the size of the books list
    public int sizeBooksList(){
        return booksListSize;
    }
    // [12] Returns the size of the members list
    public int sizeMembersList(){
        return membersListSize;
    }

    // [13] Issue a book to a member if it exists, member has less than 10 books issued and is not issued by another member
    public boolean issueBook(long bookAccNumber, long cpr){
        Book newBook ;
        LibMember newMember;
        int getBookIndex = searchBook(bookAccNumber);
        int getMemberIndex = searchMember(cpr);

        // checking if the book and member exists or not , if not will return -1
        if (getBookIndex != -1 && getMemberIndex !=-1){
            newBook = booksList.get(getBookIndex);
            newMember = membersList.get(getMemberIndex);

            // checking if the issued with other member & the member have book less than 10
            if (newBook.getIssuedTo() == null && newMember.numBooksIssued < 10){
                newMember.booksIssued[newMember.numBooksIssued] = newBook;
                newMember.numBooksIssued++;
                newBook.setIssuedTo(newMember);
                System.out.println("The Book issue to the member !");
                return true;
            }
            else {
                System.out.println("The Book Used with other member !");
                return false;
            }
        }
        else {
            System.out.println("The Member or Book Not Found !");
            return false;
        }
    }


    // [14] Return a book from a member if it exists and is issued by the member
    public boolean returnBook(long bookAccNumber){
        int bookIndex = searchBook(bookAccNumber);

        if(bookIndex != -1){
            if(isBookIssued(booksList.get(bookIndex).getAccessionNum())){
                int memberIndex = searchMember(booksList.get(bookIndex).getIssuedTo().getCprnum());
                for(int counter = 0; counter < 10; counter++){
                    if(booksList.get(bookIndex).equals(membersList.get(memberIndex).getBooksIssued()[counter])){
                        Book[] memberBooks = membersList.get(memberIndex).getBooksIssued();
                        int numIssued = membersList.get(memberIndex).getNumBooksIssued();
                        // shift left to fill the gap so there are no null slots before numBooksIssued
                        for (int i = counter; i < numIssued - 1; i++) {
                            memberBooks[i] = memberBooks[i + 1];
                        }
                        memberBooks[numIssued - 1] = null;
                        membersList.get(memberIndex).setBooksIssued(memberBooks);
                        membersList.get(memberIndex).setNumBooksIssued(numIssued - 1);
                        booksList.get(bookIndex).setIssuedTo(null);
                        System.out.println("Book returned by member");
                        return true;
                    }
                }
            }else{
                System.out.println("Book is not issued to anyone");
                return false;
            }
        }
        System.out.println("Book not found");
        return false;
    }

    // [15] Printing all the books issued by a member currently
    public void printBooksIssued(long cpr){
        int memIndex = searchMember(cpr);
        LibMember newMember;

        if(memIndex != -1){
            newMember = membersList.get(memIndex);

            if (newMember.getNumBooksIssued() == 0) System.out.println("This member don't have any book issued !");
            else {
                System.out.println("Book Details For CPR "+cpr+" :");
                for (int i =0; i<newMember.getNumBooksIssued();i++) {
                    Book newBook = newMember.getBooksIssued()[i];
                    if (newBook != null) {
                        utils.printBookDetails(newBook);
                    }
                }
            }
        }
        else System.out.println("This member not in the list\n");
    }

    // [16] Check if the book is issued by other member
    public boolean isBookIssued(long accNum){
        int bookIndex = searchBook(accNum);
        if(bookIndex != -1){
            // this if statement check the issued if not "null" , mean the book not issued with other member else return false
            if(booksList.get(bookIndex).getIssuedTo() != null){
                return true;
            }
        }
        return false;
    }
}
