package backend;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Objects;

public class Book {

    private int idBook;
    private Category category = new Category();
    private String title;
    private String publisher;
    private String author;

    public Book() {
    }

    public Book(Category category, String title, String publisher, String author) {
        this.category = category;
        this.title = title;
        this.publisher = publisher;
        this.author = author;
    }

    public int getIdBook() {
        return idBook;
    }

    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Book getById(int id) {
        Book book = new Book();
        String sql = "SELECT "
                + "b.idbook AS idbook, "
                + "b.title AS title, "
                + "b.publisher AS publisher, "
                + "b.author AS author, "
                + "c.idcategory AS idcategory, "
                + "c.name AS name, "
                + "c.description AS description "
                + "FROM book b "
                + "LEFT JOIN category c ON b.category_id = c.idcategory "
                + "WHERE b.idbook = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return book;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                book = mapResultSet(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return book;
    }

    public ArrayList<Book> getAll() {
        ArrayList<Book> listBook = new ArrayList<>();
        String sql = "SELECT "
                + "b.idbook AS idbook, "
                + "b.title AS title, "
                + "b.publisher AS publisher, "
                + "b.author AS author, "
                + "c.idcategory AS idcategory, "
                + "c.name AS name, "
                + "c.description AS description "
                + "FROM book b "
                + "LEFT JOIN category c ON b.category_id = c.idcategory";

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return listBook;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                listBook.add(mapResultSet(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listBook;
    }

    public ArrayList<Book> search(String keyword) {
        ArrayList<Book> listBook = new ArrayList<>();
        String escaped = DBHelper.escape(keyword);

        String sql = "SELECT "
                + "b.idbook AS idbook, "
                + "b.title AS title, "
                + "b.publisher AS publisher, "
                + "b.author AS author, "
                + "c.idcategory AS idcategory, "
                + "c.name AS name, "
                + "c.description AS description "
                + "FROM book b "
                + "LEFT JOIN category c ON b.category_id = c.idcategory "
                + "WHERE b.title LIKE '%" + escaped + "%' "
                + "OR b.publisher LIKE '%" + escaped + "%' "
                + "OR b.author LIKE '%" + escaped + "%' "
                + "OR c.name LIKE '%" + escaped + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return listBook;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                listBook.add(mapResultSet(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listBook;
    }

    public void save() {
        String escapedTitle = DBHelper.escape(this.title);
        String escapedPublisher = DBHelper.escape(this.publisher);
        String escapedAuthor = DBHelper.escape(this.author);
        int categoryId = this.getCategory().getIdCategory();

        if (getById(idBook).getIdBook() == 0) {
            String sql = "INSERT INTO book (title, category_id, author, publisher) VALUES ("
                    + "'" + escapedTitle + "', "
                    + categoryId + ", "
                    + "'" + escapedAuthor + "', "
                    + "'" + escapedPublisher + "'"
                    + ")";
            this.idBook = DBHelper.insertQueryGetId(sql);
        } else {
            String sql = "UPDATE book SET "
                    + "title = '" + escapedTitle + "', "
                    + "category_id = " + categoryId + ", "
                    + "author = '" + escapedAuthor + "', "
                    + "publisher = '" + escapedPublisher + "' "
                    + "WHERE idbook = " + this.idBook;
            DBHelper.executeQuery(sql);
        }
    }

    public void delete() {
        String sql = "DELETE FROM book WHERE idbook = " + this.idBook;
        DBHelper.executeQuery(sql);
    }

    private Book mapResultSet(ResultSet rs) throws Exception {
        Book book = new Book();
        book.setIdBook(rs.getInt("idbook"));
        book.getCategory().setIdCategory(rs.getInt("idcategory"));
        book.getCategory().setName(rs.getString("name"));
        book.getCategory().setDescription(rs.getString("description"));
        book.setTitle(rs.getString("title"));
        book.setPublisher(rs.getString("publisher"));
        book.setAuthor(rs.getString("author"));
        return book;
    }

    @Override
    public String toString() {
        return title != null ? title : "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book other = (Book) o;
        return idBook == other.idBook;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idBook);
    }
}
