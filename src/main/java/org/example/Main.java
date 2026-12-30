package org.example;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.sql.SQLOutput;
import java.util.List;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {

            ObjectMapper objectMapper = new ObjectMapper();

            //Read the json file into catalogwrapper object
            CatalogWrapper wrapper = objectMapper.readValue(new File("src/main/resources/sample.json"), CatalogWrapper.class);
            System.out.println("JSON successfully converted");
            List<Book> books = wrapper.getCatalog().getBook();


            for (Book book : books){

                System.out.println("ID: " + book.getId());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Genre: " + book.getGenre());
                System.out.println("Price: " + book.getPrice());
                System.out.println("Publish Date: " + book.getPublish_date());
                System.out.println("Description: " + book.getDescription());
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //System.out.printf("Hello and welcome!");

        //for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
          //  System.out.println("i = " + i);
       // }
    }
}