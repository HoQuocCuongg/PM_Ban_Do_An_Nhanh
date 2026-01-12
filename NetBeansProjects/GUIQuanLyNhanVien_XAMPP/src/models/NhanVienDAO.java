package models;

import database.DatabaseHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    // THÊM
    public int add(NhanVien nv) {
        String sql = "INSERT INTO NhanVien(name, age, phone, address) VALUES (?,?,?,?)";
        try (
            Connection conn = DatabaseHelper.getDBConnect();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, nv.getName());
            ps.setInt(2, nv.getAge());
            ps.setString(3, nv.getPhone());
            ps.setString(4, nv.getAddress());
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
            return -1;
        }
    }

    // SỬA
    public int update(NhanVien nv) {
        String sql = "UPDATE NhanVien SET name=?, age=?, phone=?, address=? WHERE id=?";
        try (
            Connection conn = DatabaseHelper.getDBConnect();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, nv.getName());
            ps.setInt(2, nv.getAge());
            ps.setString(3, nv.getPhone());
            ps.setString(4, nv.getAddress());
            ps.setInt(5, nv.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
            return -1;
        }
    }

    // XOÁ
    public int delete(int id) {
        String sql = "DELETE FROM NhanVien WHERE id=?";
        try (
            Connection conn = DatabaseHelper.getDBConnect();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
            return -1;
        }
    }

    // HIỂN THỊ
    public List<NhanVien> getAll() {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";
        try (
            Connection conn = DatabaseHelper.getDBConnect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            while (rs.next()) {
                list.add(new NhanVien(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("address")
                ));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return list;
    }

    // TÌM THEO ID
    public NhanVien getNhanVienByID(int id) {
        String sql = "SELECT * FROM NhanVien WHERE id=?";
        try (
            Connection conn = DatabaseHelper.getDBConnect();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new NhanVien(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("address")
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }
}