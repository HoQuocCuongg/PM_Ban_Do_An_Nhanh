package test;

import database.DatabaseHelper;
import models.NhanVien;
import models.NhanVienDAO;

public class MainTestNhanVien {

    public static void main(String[] args) {

        if (DatabaseHelper.getDBConnect() != null) {
            System.out.println("KẾT NỐI THÀNH CÔNG");

            NhanVienDAO dao = new NhanVienDAO();

            // THÊM
            dao.add(new NhanVien(0, "Test", 20, "0900000000", "CT"));

            // HIỂN THỊ
            for (NhanVien nv : dao.getAll()) {
                System.out.println(nv);
            }

            // TÌM
            NhanVien nv = dao.getNhanVienByID(1);
            if (nv != null) {
                System.out.println("TÌM THẤY: " + nv);
            }
        }
    }
}
