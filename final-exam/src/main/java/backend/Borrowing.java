package backend;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class Borrowing {

    private int idBorrowing;
    private Member member = new Member();
    private Book book = new Book();
    private String dateBorrow;
    private String dateReturn;

    public Borrowing() {
    }

    public Borrowing(Member member, Book book, String dateBorrow, String dateReturn) {
        this.member = member;
        this.book = book;
        this.dateBorrow = dateBorrow;
        this.dateReturn = dateReturn;
    }

    public int getIdBorrowing() {
        return idBorrowing;
    }

    public void setIdBorrowing(int idBorrowing) {
        this.idBorrowing = idBorrowing;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getDateBorrow() {
        return dateBorrow;
    }

    public void setDateBorrow(String dateBorrow) {
        this.dateBorrow = dateBorrow;
    }

    public String getDateReturn() {
        return dateReturn;
    }

    public void setDateReturn(String dateReturn) {
        this.dateReturn = dateReturn;
    }

    public boolean isReturned() {
        return dateReturn != null && !dateReturn.trim().isEmpty();
    }

    public String getStatus() {
        return isReturned() ? "Returned" : "Borrowed";
    }

    private static final String BASE_SELECT = "SELECT "
            + "br.idborrowing AS idborrowing, "
            + "br.date_borrow AS date_borrow, "
            + "br.date_return AS date_return, "
            + "m.idmember AS idmember, "
            + "m.name AS member_name, "
            + "m.address AS member_address, "
            + "m.phone AS member_phone, "
            + "b.idbook AS idbook, "
            + "b.title AS book_title, "
            + "b.publisher AS book_publisher, "
            + "b.author AS book_author, "
            + "c.idcategory AS idcategory, "
            + "c.name AS category_name, "
            + "c.description AS category_description "
            + "FROM borrowing br "
            + "LEFT JOIN member m ON br.member_id = m.idmember "
            + "LEFT JOIN book b ON br.book_id = b.idbook "
            + "LEFT JOIN category c ON b.category_id = c.idcategory";

    public Borrowing getById(int id) {
        Borrowing borrowing = new Borrowing();
        ResultSet rs = DBHelper.selectQuery(BASE_SELECT + " WHERE br.idborrowing = " + id);

        if (rs == null) {
            return borrowing;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                borrowing = mapResultSet(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return borrowing;
    }

    public ArrayList<Borrowing> getAll() {
        ArrayList<Borrowing> listBorrowing = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery(BASE_SELECT + " ORDER BY br.idborrowing DESC");

        if (rs == null) {
            return listBorrowing;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                listBorrowing.add(mapResultSet(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listBorrowing;
    }

    public ArrayList<Borrowing> search(String keyword) {
        ArrayList<Borrowing> listBorrowing = new ArrayList<>();
        String escaped = DBHelper.escape(keyword);

        String sql = BASE_SELECT
                + " WHERE m.name LIKE '%" + escaped + "%' "
                + "OR b.title LIKE '%" + escaped + "%' "
                + "OR br.date_borrow LIKE '%" + escaped + "%' "
                + "OR br.date_return LIKE '%" + escaped + "%' "
                + "ORDER BY br.idborrowing DESC";

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return listBorrowing;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                listBorrowing.add(mapResultSet(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listBorrowing;
    }

    public boolean save() {
        int memberId = this.getMember().getIdMember();
        int bookId = this.getBook().getIdBook();
        String borrowDateSql = formatSqlDate(this.dateBorrow);
        String returnDateSql = formatSqlDate(this.dateReturn);

        if (getById(idBorrowing).getIdBorrowing() == 0) {
            String sql = "INSERT INTO borrowing (member_id, book_id, date_borrow, date_return) VALUES ("
                    + memberId + ", "
                    + bookId + ", "
                    + borrowDateSql + ", "
                    + returnDateSql
                    + ")";
            int generatedId = DBHelper.insertQueryGetId(sql);
            if (generatedId != -1) {
                this.idBorrowing = generatedId;
                return true;
            }
            return false;
        } else {
            String sql = "UPDATE borrowing SET "
                    + "member_id = " + memberId + ", "
                    + "book_id = " + bookId + ", "
                    + "date_borrow = " + borrowDateSql + ", "
                    + "date_return = " + returnDateSql + " "
                    + "WHERE idborrowing = " + this.idBorrowing;
            return DBHelper.executeQuery(sql);
        }
    }

    public boolean markReturned(String returnDate) {
        this.dateReturn = returnDate;
        String sql = "UPDATE borrowing SET date_return = " + formatSqlDate(returnDate)
                + " WHERE idborrowing = " + this.idBorrowing;
        return DBHelper.executeQuery(sql);
    }

    public boolean delete() {
        String sql = "DELETE FROM borrowing WHERE idborrowing = " + this.idBorrowing;
        return DBHelper.executeQuery(sql);
    }

    public static int count() {
        return DBHelper.countQuery("SELECT COUNT(*) FROM borrowing");
    }

    public static int countActive() {
        return DBHelper.countQuery("SELECT COUNT(*) FROM borrowing WHERE date_return IS NULL");
    }

    private String formatSqlDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return "NULL";
        }
        return "'" + DBHelper.escape(date.trim()) + "'";
    }

    private Borrowing mapResultSet(ResultSet rs) throws Exception {
        Borrowing borrowing = new Borrowing();
        borrowing.setIdBorrowing(rs.getInt("idborrowing"));
        borrowing.setDateBorrow(rs.getString("date_borrow"));
        borrowing.setDateReturn(rs.getString("date_return"));

        borrowing.getMember().setIdMember(rs.getInt("idmember"));
        borrowing.getMember().setName(rs.getString("member_name"));
        borrowing.getMember().setAddress(rs.getString("member_address"));
        borrowing.getMember().setPhone(rs.getString("member_phone"));

        borrowing.getBook().setIdBook(rs.getInt("idbook"));
        borrowing.getBook().setTitle(rs.getString("book_title"));
        borrowing.getBook().setPublisher(rs.getString("book_publisher"));
        borrowing.getBook().setAuthor(rs.getString("book_author"));

        borrowing.getBook().getCategory().setIdCategory(rs.getInt("idcategory"));
        borrowing.getBook().getCategory().setName(rs.getString("category_name"));
        borrowing.getBook().getCategory().setDescription(rs.getString("category_description"));

        return borrowing;
    }
}
