package SinhVienOOP;

import java.util.*;

public class QuanLySinhVien {
    private ArrayList<SinhVien> danhSach;
    private Scanner scanner;

    public QuanLySinhVien() {
        danhSach = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // 1. Thêm sinh viên
    public void themSinhVien() {
        System.out.print("Nhập tên sinh viên (nhập '0' để dừng): ");
        while (true) {
            String ten = scanner.nextLine().trim();
            if (ten.equals("0"))
                break;
            if (ten.isEmpty()) {
                System.out.println("Tên không được để trống! Nhập lại:");
                continue;
            }
            danhSach.add(new SinhVien(ten));
            System.out.println("Đã thêm: " + ten);
            System.out.print("Nhập tên tiếp (0 để dừng): ");
        }
    }

    // 2. Xuất danh sách
    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("\n--- Danh sách sinh viên ---");
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }
    }

    // 3. Sửa sinh viên
    public void suaSinhVien() {
        xuatDanhSach();
        if (danhSach.isEmpty())
            return;

        System.out.print("Nhập số thứ tự sinh viên cần sửa: ");
        int stt = Integer.parseInt(scanner.nextLine());
        if (stt < 1 || stt > danhSach.size()) {
            System.out.println("Số thứ tự không hợp lệ!");
            return;
        }

        System.out.print("Nhập tên mới: ");
        String tenMoi = scanner.nextLine().trim();
        if (tenMoi.isEmpty()) {
            System.out.println("Tên không được để trống!");
            return;
        }

        danhSach.get(stt - 1).setHoTen(tenMoi);
        System.out.println("Đã sửa thành công!");
    }

    // 4. Xóa sinh viên chứa từ khóa
    public void xoaSinhVienChuaTu(String tuKhoa) {
        if (tuKhoa.trim().isEmpty()) {
            System.out.println("Từ khóa không được để trống!");
            return;
        }

        int count = 0;
        Iterator<SinhVien> iterator = danhSach.iterator();
        while (iterator.hasNext()) {
            SinhVien sv = iterator.next();
            if (sv.getHoTen().toLowerCase().contains(tuKhoa.toLowerCase())) {
                iterator.remove();
                count++;
            }
        }
        System.out.println("Đã xóa " + count + " sinh viên chứa '" + tuKhoa + "'.");
    }

    // 5. Tìm sinh viên có tên chứa "An"
    public void timSinhVienChuaAn() {
        System.out.println("\n--- Sinh viên có tên chứa 'An' ---");
        boolean found = false;
        for (SinhVien sv : danhSach) {
            if (sv.getHoTen().toLowerCase().contains("an")) {
                System.out.println("- " + sv);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sinh viên nào có tên chứa 'An'.");
        }
    }

    // 6. Sắp xếp sinh viên theo tên (A → Z, không phân biệt hoa thường)
    public void sapXepSinhVien() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách trống, không thể sắp xếp!");
            return;
        }

        Collections.sort(danhSach, (sv1, sv2) -> sv1.getHoTen().compareToIgnoreCase(sv2.getHoTen()));

        System.out.println("Đã sắp xếp danh sách theo thứ tự bảng chữ cái!");
        xuatDanhSach();
    }

    // 7. Xuất số lượng sinh viên
    public void xuatSoLuong() {
        System.out.println("Số lượng sinh viên hiện tại: " + danhSach.size());
    }

    // Menu
    public void hienThiMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         QUẢN LÝ SINH VIÊN (OOP)");
        System.out.println("=".repeat(50));
        System.out.println("1. Thêm Sinh viên");
        System.out.println("2. Xuất danh sách sinh viên");
        System.out.println("3. Sửa Sinh viên");
        System.out.println("4. Xóa Sinh viên chứa tên bất kỳ");
        System.out.println("5. Tìm Sinh viên có tên chứa 'An'");
        System.out.println("6. Sắp xếp Sinh viên");
        System.out.println("7. Xuất số lượng sinh viên");
        System.out.println("0. Thoát");
        System.out.print("Nhập lựa chọn: ");
    }

    // Chạy chương trình
    public void run() {
        while (true) {
            hienThiMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    themSinhVien();
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    suaSinhVien();
                    break;
                case 4:
                    System.out.print("Nhập từ khóa cần xóa: ");
                    String tuKhoa = scanner.nextLine();
                    xoaSinhVienChuaTu(tuKhoa);
                    break;
                case 5:
                    timSinhVienChuaAn();
                    break;
                case 6:
                    sapXepSinhVien();
                    break;
                case 7:
                    xuatSoLuong();
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
    }
}