package HoQuocCuong_Interface;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class QuanLyHoaDon {
    private static ArrayList<HoaDonImpl> danhSachHoaDon = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("          HE THONG QUAN LY HOA DON");
        System.out.println("          Nguoi dung: Nguyen Doan Trang");
        System.out.println("          Ngay: 20/11/2025");
        System.out.println("════════════════════════════════════════════════════════════\n");
        
        // Khởi tạo dữ liệu mẫu
        khoiTaoDuLieuMau();
        
        // Menu chương trình
        boolean tiepTuc = true;
        while (tiepTuc) {
            hienThiMenu();
            int luaChon = nhapLuaChon();
            
            switch (luaChon) {
                case 1:
                    themHoaDonMoi();
                    break;
                case 2:
                    hienThiTatCaHoaDon();
                    break;
                case 3:
                    timKiemHoaDon();
                    break;
                case 4:
                    thanhToanHoaDon();
                    break;
                case 5:
                    kiemTraVaTinhPhiTreHan();
                    break;
                case 6:
                    hienThiHoaDonQuaHan();
                    break;
                case 7:
                    thongKe();
                    break;
                case 0:
                    tiepTuc = false;
                    System.out.println("\n✓ Cam on ban da su dung he thong!");
                    break;
                default:
                    System.out.println("\n⚠ Lua chon khong hop le!\n");
            }
        }
        
        scanner.close();
    }
    
    private static void hienThiMenu() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    MENU CHINH                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Them hoa don moi                                       ║");
        System.out.println("║  2. Hien thi tat ca hoa don                                ║");
        System.out.println("║  3. Tim kiem hoa don                                       ║");
        System.out.println("║  4. Thanh toan hoa don                                     ║");
        System.out.println("║  5. Kiem tra va tinh phi tre han                           ║");
        System.out.println("║  6. Hien thi hoa don qua han                               ║");
        System.out.println("║  7. Thong ke                                               ║");
        System.out.println("║  0. Thoat chuong trinh                                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.print("Nhap lua chon cua ban: ");
    }
    
    private static int nhapLuaChon() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void khoiTaoDuLieuMau() {
        Calendar cal = Calendar.getInstance();
        
        // Hóa đơn đã quá hạn 5 ngày
        cal.add(Calendar.DAY_OF_MONTH, -5);
        HoaDonImpl hd1 = new HoaDonImpl("HD001", "Nguyen Van A", 
                                        1500000, cal.getTime());
        
        // Hóa đơn đã quá hạn 10 ngày
        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -10);
        HoaDonImpl hd2 = new HoaDonImpl("HD002", "Tran Thi B", 
                                        2500000, cal.getTime());
        
        // Hóa đơn còn 3 ngày
        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 3);
        HoaDonImpl hd3 = new HoaDonImpl("HD003", "Le Van C", 
                                        3000000, cal.getTime());
        
        // Hóa đơn còn 7 ngày
        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        HoaDonImpl hd4 = new HoaDonImpl("HD004", "Pham Thi D", 
                                        1800000, cal.getTime());
        
        // Hóa đơn đã thanh toán
        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 5);
        HoaDonImpl hd5 = new HoaDonImpl("HD005", "Hoang Van E", 
                                        4500000, cal.getTime());
        hd5.danhDauDaThanhToan();
        
        danhSachHoaDon.add(hd1);
        danhSachHoaDon.add(hd2);
        danhSachHoaDon.add(hd3);
        danhSachHoaDon.add(hd4);
        danhSachHoaDon.add(hd5);
        
        System.out.println("✓ Da khoi tao " + danhSachHoaDon.size() + " hoa don mau.\n");
    }
    
    private static void themHoaDonMoi() {
        System.out.println("\n--- THEM HOA DON MOI ---\n");
        
        System.out.print("Nhap ma hoa don: ");
        String maHD = scanner.nextLine();
        
        System.out.print("Nhap ten khach hang: ");
        String tenKH = scanner.nextLine();
        
        System.out.print("Nhap tong tien: ");
        double tongTien = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Nhap so ngay den han thanh toan: ");
        int soNgay = Integer.parseInt(scanner.nextLine());
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, soNgay);
        
        HoaDonImpl hoaDonMoi = new HoaDonImpl(maHD, tenKH, tongTien, cal.getTime());
        danhSachHoaDon.add(hoaDonMoi);
        
        System.out.println("\n✓ Da them hoa don thanh cong!");
        hoaDonMoi.hienThiThongTin();
        System.out.println();
    }
    
    private static void hienThiTatCaHoaDon() {
        System.out.println("\n--- DANH SACH TAT CA HOA DON ---\n");
        
        if (danhSachHoaDon.isEmpty()) {
            System.out.println("⚠ Chua co hoa don nao!\n");
            return;
        }
        
        for (int i = 0; i < danhSachHoaDon.size(); i++) {
            System.out.println("HOA DON #" + (i + 1) + ":");
            danhSachHoaDon.get(i).hienThiThongTin();
            System.out.println();
        }
    }
    
    private static void timKiemHoaDon() {
        System.out.println("\n--- TIM KIEM HOA DON ---\n");
        System.out.print("Nhap ma hoa don can tim: ");
        String maHD = scanner.nextLine();
        
        HoaDonImpl hoaDon = timHoaDonTheoMa(maHD);
        
        if (hoaDon != null) {
            System.out.println("\n✓ Tim thay hoa don:");
            hoaDon.hienThiThongTin();
        } else {
            System.out.println("\n⚠ Khong tim thay hoa don co ma: " + maHD);
        }
        System.out.println();
    }
    
    private static void thanhToanHoaDon() {
        System.out.println("\n--- THANH TOAN HOA DON ---\n");
        System.out.print("Nhap ma hoa don can thanh toan: ");
        String maHD = scanner.nextLine();
        
        HoaDonImpl hoaDon = timHoaDonTheoMa(maHD);
        
        if (hoaDon != null) {
            hoaDon.danhDauDaThanhToan();
        } else {
            System.out.println("\n⚠ Khong tim thay hoa don co ma: " + maHD + "\n");
        }
    }
    
    private static void kiemTraVaTinhPhiTreHan() {
        System.out.println("\n--- KIEM TRA VA TINH PHI TRE HAN ---\n");
        
        int soHoaDonQuaHan = 0;
        for (HoaDonImpl hd : danhSachHoaDon) {
            if (!hd.isDaThanhToan()) {
                hd.tinhPhiTreHan();
                if (hd.kiemTraQuaHan()) {
                    soHoaDonQuaHan++;
                }
                System.out.println();
            }
        }
        
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("Tong so hoa don qua han: " + soHoaDonQuaHan);
        System.out.println("════════════════════════════════════════════════════════════\n");
    }
    
    private static void hienThiHoaDonQuaHan() {
        System.out.println("\n--- DANH SACH HOA DON QUA HAN ---\n");
        
        boolean coHoaDonQuaHan = false;
        for (HoaDonImpl hd : danhSachHoaDon) {
            if (hd.kiemTraQuaHan()) {
                hd.hienThiThongTin();
                System.out.println();
                coHoaDonQuaHan = true;
            }
        }
        
        if (!coHoaDonQuaHan) {
            System.out.println("✓ Khong co hoa don nao qua han!\n");
        }
    }
    
    private static void thongKe() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    THONG KE HOA DON                        ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        
        int tongSoHoaDon = danhSachHoaDon.size();
        int soHoaDonDaThanhToan = 0;
        int soHoaDonChuaThanhToan = 0;
        int soHoaDonQuaHan = 0;
        double tongTienDaThanhToan = 0;
        double tongTienChuaThanhToan = 0;
        double tongPhiTreHan = 0;
        
        for (HoaDonImpl hd : danhSachHoaDon) {
            if (hd.isDaThanhToan()) {
                soHoaDonDaThanhToan++;
                tongTienDaThanhToan += hd.getTongTien() + hd.getPhiTreHan();
            } else {
                soHoaDonChuaThanhToan++;
                tongTienChuaThanhToan += hd.getTongTien() + hd.getPhiTreHan();
                if (hd.kiemTraQuaHan()) {
                    soHoaDonQuaHan++;
                }
            }
            tongPhiTreHan += hd.getPhiTreHan();
        }
        
        System.out.println("║ Tong so hoa don           : " + String.format("%-28d", tongSoHoaDon) + "║");
        System.out.println("║ Da thanh toan             : " + String.format("%-28d", soHoaDonDaThanhToan) + "║");
        System.out.println("║ Chua thanh toan           : " + String.format("%-28d", soHoaDonChuaThanhToan) + "║");
        System.out.println("║ Hoa don qua han          : " + String.format("%-28d", soHoaDonQuaHan) + "║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Tong tien da thu          : " + String.format("%-28s", 
            String.format("%,.0f VND", tongTienDaThanhToan)) + "║");
        System.out.println("║ Tong tien con no          : " + String.format("%-28s", 
            String.format("%,.0f VND", tongTienChuaThanhToan)) + "║");
        System.out.println("║ Tong phi tre han          : " + String.format("%-28s", 
            String.format("%,.0f VND", tongPhiTreHan)) + "║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }
    
    private static HoaDonImpl timHoaDonTheoMa(String maHD) {
        for (HoaDonImpl hd : danhSachHoaDon) {
            if (hd.getMaHoaDon().equalsIgnoreCase(maHD)) {
                return hd;
            }
        }
        return null;
    }
}