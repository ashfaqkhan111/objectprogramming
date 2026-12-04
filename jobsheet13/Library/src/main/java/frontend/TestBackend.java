package frontend;

import backend.Book;
import backend.Category;

public class TestBackend {

    public static void main(String[] args) {
        Category cat1 = new Category("Novel", "Novel book collection");
        Category cat2 = new Category("Reference", "Academic reference books");
        Category cat3 = new Category("Comic", "Children comics");

        // test insert
        cat1.save();
        cat2.save();
        cat3.save();

        // test update
        cat2.setDescription("Academic reference book collection");
        cat2.save();

        // test delete
        cat3.delete();

        // test select all
        for (Category c : new Category().getAll()) {
            System.out.println("Name: " + c.getName() + ", Desc: " + c.getDescription());
        }

        // test search
        for (Category c : new Category().search("reference")) {
            System.out.println("Name: " + c.getName() + ", Desc: " + c.getDescription());
        }

        // test Book
        Book book1 = new Book(cat1, "Golden Cucumber", "Elex Media", "Bang Supit");
        Book book2 = new Book(cat2, "Linear Methods", "Springer", "Alex Baldwin");
        Book book3 = new Book(cat1, "Bright Star", "Erlangga", "Mat Sewoot");

        book1.save();
        book2.save();

        book2.setTitle("Linear Algebra");
        book2.save();

        book3.delete();

        for (Book b : new Book().getAll()) {
            System.out.println("Category: " + b.getCategory().getName() + ", Title: " + b.getTitle());
        }

        for (Book b : new Book().search("Golden")) {
            System.out.println("Category: " + b.getCategory().getName() + ", Title: " + b.getTitle());
        }
    }
}
