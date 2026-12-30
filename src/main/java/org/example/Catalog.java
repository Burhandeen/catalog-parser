package org.example;
import java.util.List;

public class Catalog {
    private List<Book> book;

    public List<Book> getBook(){
        return book;
    }

    public void setBooks(List<Book> book){
        this.book = book;
    }
}
