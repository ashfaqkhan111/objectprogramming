package backend;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Objects;

public class Category {

    private int idCategory;
    private String name;
    private String description;

    public Category() {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public int getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(int idCategory) {
        this.idCategory = idCategory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getById(int id) {
        Category category = new Category();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM category WHERE idcategory = " + id);

        if (rs == null) {
            return category;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                category = new Category();
                category.setIdCategory(rs.getInt("idcategory"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return category;
    }

    public ArrayList<Category> getAll() {
        ArrayList<Category> listCategory = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM category ORDER BY idcategory DESC");

        if (rs == null) {
            return listCategory;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                Category category = new Category();
                category.setIdCategory(rs.getInt("idcategory"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                listCategory.add(category);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listCategory;
    }

    public ArrayList<Category> search(String keyword) {
        ArrayList<Category> listCategory = new ArrayList<>();
        String escaped = DBHelper.escape(keyword);

        String sql = "SELECT * FROM category WHERE "
                + "name LIKE '%" + escaped + "%' "
                + "OR description LIKE '%" + escaped + "%' "
                + "ORDER BY idcategory DESC";

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return listCategory;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                Category category = new Category();
                category.setIdCategory(rs.getInt("idcategory"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                listCategory.add(category);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listCategory;
    }

    public boolean save() {
        String escapedName = DBHelper.escape(this.name);
        String escapedDesc = DBHelper.escape(this.description);

        if (getById(idCategory).getIdCategory() == 0) {
            String sql = "INSERT INTO category (name, description) VALUES ("
                    + "'" + escapedName + "', "
                    + "'" + escapedDesc + "'"
                    + ")";
            int generatedId = DBHelper.insertQueryGetId(sql);
            if (generatedId != -1) {
                this.idCategory = generatedId;
                return true;
            }
            return false;
        } else {
            String sql = "UPDATE category SET "
                    + "name = '" + escapedName + "', "
                    + "description = '" + escapedDesc + "' "
                    + "WHERE idcategory = " + this.idCategory;
            return DBHelper.executeQuery(sql);
        }
    }

    public boolean delete() {
        String sql = "DELETE FROM category WHERE idcategory = " + this.idCategory;
        return DBHelper.executeQuery(sql);
    }

    public static int count() {
        return DBHelper.countQuery("SELECT COUNT(*) FROM category");
    }

    @Override
    public String toString() {
        return name != null ? name : "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category)) return false;
        Category other = (Category) o;
        return idCategory == other.idCategory;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCategory);
    }
}
