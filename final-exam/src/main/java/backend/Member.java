package backend;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Objects;

public class Member {

    private int idMember;
    private String name;
    private String address;
    private String phone;

    public Member() {
    }

    public Member(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public int getIdMember() {
        return idMember;
    }

    public void setIdMember(int idMember) {
        this.idMember = idMember;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Member getById(int id) {
        Member member = new Member();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM member WHERE idmember = " + id);

        if (rs == null) {
            return member;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                member = new Member();
                member.setIdMember(rs.getInt("idmember"));
                member.setName(rs.getString("name"));
                member.setAddress(rs.getString("address"));
                member.setPhone(rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return member;
    }

    public ArrayList<Member> getAll() {
        ArrayList<Member> listMember = new ArrayList<>();
        ResultSet rs = DBHelper.selectQuery("SELECT * FROM member ORDER BY idmember DESC");

        if (rs == null) {
            return listMember;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                Member member = new Member();
                member.setIdMember(rs.getInt("idmember"));
                member.setName(rs.getString("name"));
                member.setAddress(rs.getString("address"));
                member.setPhone(rs.getString("phone"));
                listMember.add(member);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listMember;
    }

    public ArrayList<Member> search(String keyword) {
        ArrayList<Member> listMember = new ArrayList<>();
        String escaped = DBHelper.escape(keyword);

        String sql = "SELECT * FROM member WHERE "
                + "name LIKE '%" + escaped + "%' "
                + "OR address LIKE '%" + escaped + "%' "
                + "OR phone LIKE '%" + escaped + "%' "
                + "ORDER BY idmember DESC";

        ResultSet rs = DBHelper.selectQuery(sql);

        if (rs == null) {
            return listMember;
        }

        try (Statement stmt = rs.getStatement()) {
            while (rs.next()) {
                Member member = new Member();
                member.setIdMember(rs.getInt("idmember"));
                member.setName(rs.getString("name"));
                member.setAddress(rs.getString("address"));
                member.setPhone(rs.getString("phone"));
                listMember.add(member);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listMember;
    }

    public boolean save() {
        String escapedName = DBHelper.escape(this.name);
        String escapedAddress = DBHelper.escape(this.address);
        String escapedPhone = DBHelper.escape(this.phone);

        if (getById(idMember).getIdMember() == 0) {
            String sql = "INSERT INTO member (name, address, phone) VALUES ("
                    + "'" + escapedName + "', "
                    + "'" + escapedAddress + "', "
                    + "'" + escapedPhone + "'"
                    + ")";
            int generatedId = DBHelper.insertQueryGetId(sql);
            if (generatedId != -1) {
                this.idMember = generatedId;
                return true;
            }
            return false;
        } else {
            String sql = "UPDATE member SET "
                    + "name = '" + escapedName + "', "
                    + "address = '" + escapedAddress + "', "
                    + "phone = '" + escapedPhone + "' "
                    + "WHERE idmember = " + this.idMember;
            return DBHelper.executeQuery(sql);
        }
    }

    public boolean delete() {
        String sql = "DELETE FROM member WHERE idmember = " + this.idMember;
        return DBHelper.executeQuery(sql);
    }

    public static int count() {
        return DBHelper.countQuery("SELECT COUNT(*) FROM member");
    }

    @Override
    public String toString() {
        return name != null ? name : "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member other = (Member) o;
        return idMember == other.idMember;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMember);
    }
}
