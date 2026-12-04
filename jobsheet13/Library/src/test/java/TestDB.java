import backend.Book;
import backend.Borrowing;
import backend.Category;
import backend.Member;

public class TestDB {

    public static void main(String[] args) {
        // 1. Test Category CRUD
        Category cat1 = new Category("Novel", "Novel book collection");
        Category cat2 = new Category("Reference", "Academic reference books");
        Category cat3 = new Category("Comic", "Children comics");

        cat1.save();
        cat2.save();
        cat3.save();

        cat2.setDescription("Updated academic reference collection");
        cat2.save();

        cat3.delete();

        System.out.println("=== Categories (getAll) ===");
        for (Category c : new Category().getAll()) {
            System.out.println(c.getIdCategory() + " | " + c.getName() + " | " + c.getDescription());
        }

        System.out.println("=== Categories (search 'academic') ===");
        for (Category c : new Category().search("academic")) {
            System.out.println(c.getIdCategory() + " | " + c.getName() + " | " + c.getDescription());
        }

        // 2. Test Member CRUD
        Member mem1 = new Member("Alice", "123 Main St", "08123456789");
        Member mem2 = new Member("Bob", "456 Oak Ave", "08987654321");

        mem1.save();
        mem2.save();

        mem1.setAddress("789 Pine Rd");
        mem1.save();

        System.out.println("=== Members (getAll) ===");
        for (Member m : new Member().getAll()) {
            System.out.println(m.getIdMember() + " | " + m.getName() + " | " + m.getAddress() + " | " + m.getPhone());
        }

        System.out.println("=== Members (search 'Alice') ===");
        for (Member m : new Member().search("Alice")) {
            System.out.println(m.getIdMember() + " | " + m.getName());
        }

        // 3. Test Book CRUD
        Book book1 = new Book(cat1, "Timun Mas", "Elex Media", "Bang Supit");
        Book book2 = new Book(cat2, "Linear Methods", "Springer", "Alex Baldwin");

        book1.save();
        book2.save();

        book2.setTitle("Linear Algebra");
        book2.save();

        System.out.println("=== Books (getAll) ===");
        for (Book b : new Book().getAll()) {
            System.out.println(b.getIdBook() + " | " + b.getCategory().getName() + " | " + b.getTitle() + " | " + b.getAuthor());
        }

        System.out.println("=== Books (search 'Timun') ===");
        for (Book b : new Book().search("Timun")) {
            System.out.println(b.getIdBook() + " | " + b.getTitle());
        }

        // 4. Test Borrowing CRUD
        Borrowing loan1 = new Borrowing(mem1, book1, "2026-12-01", null);
        loan1.save();

        loan1.setDateReturn("2026-12-08");
        loan1.save();

        System.out.println("=== Borrowings (getAll) ===");
        for (Borrowing p : new Borrowing().getAll()) {
            System.out.println(p.getIdBorrowing() + " | " + p.getMember().getName()
                    + " | " + p.getBook().getTitle()
                    + " | " + p.getDateBorrow() + " -> " + p.getDateReturn());
        }

        System.out.println("=== Borrowings (search 'Alice') ===");
        for (Borrowing p : new Borrowing().search("Alice")) {
            System.out.println(p.getIdBorrowing() + " | " + p.getMember().getName() + " | " + p.getBook().getTitle());
        }

        // Uncomment below if you want to clean up the test records afterward:
        // loan1.delete();
        // book1.delete();
        // book2.delete();
        // mem1.delete();
        // mem2.delete();
        // cat1.delete();
        // cat2.delete();
    }
}
