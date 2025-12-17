package HoQuocCuong_Interface;
public class QuanLyXeHoi {
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("          HE THONG QUAN LY XE HOI");
        System.out.println("          By: Nguyen Doan Trang");
        System.out.println("          Ngay: 20/11/2025");
        System.out.println("════════════════════════════════════════════════════════════\n");
        
        // Test 1: Tạo xe bằng constructor có tham số
        System.out.println("--- TEST 1: TAO XE MOI ---\n");
        XeHoiImpl xe1 = new XeHoiImpl("Toyota", "Camry", 2023, "Xang", 5000.5);
        xe1.hienThiThongTin();
        System.out.println();
        
        // Test 2: Tạo xe bằng constructor mặc định
        System.out.println("--- TEST 2: TAO XE BANG CONSTRUCTOR MAC DINH ---\n");
        XeHoiImpl xe2 = new XeHoiImpl();
        xe2.setHangXe("Honda");
        xe2.setMauXe("Civic");
        xe2.setNamSanXuat(2022);
        xe2.setLoaiNhienLieu("Xang");
        xe2.setSoKmDaDi(12000.0);
        xe2.hienThiThongTin();
        System.out.println();
        
        // Test 3: Bật động cơ
        System.out.println("--- TEST 3: BAT DONG CO ---\n");
        xe1.batDongCo();
        xe1.batDongCo(); // Thử bật lại lần nữa
        System.out.println();
        
        // Test 4: Tăng tốc
        System.out.println("--- TEST 4: TANG TOC ---\n");
        xe1.tangToc(50);
        xe1.tangToc(30);
        System.out.println();
        
        // Test 5: Phanh
        System.out.println("--- TEST 5: PHANH ---\n");
        xe1.phanh();
        xe1.phanh();
        xe1.phanh();
        xe1.phanh();
        xe1.phanh(); // Xe đã dừng
        System.out.println();
        
        // Test 6: Lái xe
        System.out.println("--- TEST 6: LAI XE ---\n");
        xe1.tangToc(60);
        xe1.laiXe(150.5);
        xe1.laiXe(89.3);
        System.out.println();
        
        // Test 7: Tắt động cơ
        System.out.println("--- TEST 7: TAT DONG CO ---\n");
        xe1.tatDongCo(); // Chưa giảm tốc độ
        xe1.phanh();
        xe1.phanh();
        xe1.phanh();
        xe1.phanh();
        xe1.tatDongCo(); // Đã dừng hẳn
        System.out.println();
        
        // Test 8: Hiển thị thông tin sau khi sử dụng
        System.out.println("--- TEST 8: THONG TIN SAU KHI SU DUNG ---\n");
        xe1.hienThiThongTin();
        System.out.println();
        
        // Test 9: Tạo nhiều xe khác nhau
        System.out.println("--- TEST 9: QUAN LY NHIEU XE ---\n");
        XeHoiImpl xe3 = new XeHoiImpl("Mercedes-Benz", "E-Class", 2024, "Diesel", 1500.0);
        XeHoiImpl xe4 = new XeHoiImpl("Tesla", "Model 3", 2023, "Dien", 8000.0);
        XeHoiImpl xe5 = new XeHoiImpl("BMW", "X5", 2022, "Xang", 15000.0);
        
        XeHoi[] gara = {xe1, xe2, xe3, xe4, xe5};
        
        System.out.println("DANH SACH XE TRONG GARA:");
        System.out.println("════════════════════════════════════════════════════════════");
        for (int i = 0; i < gara.length; i++) {
            System.out.println("\nXE #" + (i + 1) + ":");
            gara[i].hienThiThongTin();
        }
        System.out.println();
        
        // Test 10: Simulation - Một chuyến đi
        System.out.println("--- TEST 10: MO PHONG CHUYEN DI ---\n");
        System.out.println("Bat dau chuyen di voi xe " + xe4.toString());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        xe4.batDongCo();
        System.out.println();
        
        System.out.println("Tang toc len 60 km/h:");
        xe4.tangToc(60);
        System.out.println();
        
        System.out.println("Lai xe 50 km:");
        xe4.laiXe(50);
        System.out.println();
        
        System.out.println("Tang toc len 100 km/h:");
        xe4.tangToc(40);
        System.out.println();
        
        System.out.println("Lai xe 100 km:");
        xe4.laiXe(100);
        System.out.println();
        
        System.out.println("Phanh dan dan:");
        for (int i = 0; i < 6; i++) {
            xe4.phanh();
        }
        System.out.println();
        
        System.out.println("Tat dong co:");
        xe4.tatDongCo();
        System.out.println();
        
        System.out.println("Thong tin xe sau chuyen di:");
        xe4.hienThiThongTin();
        System.out.println();
        
        // Test 11: Thử các trường hợp lỗi
        System.out.println("--- TEST 11: XU LY CAC TRUONG HOP LOI ---\n");
        System.out.println("Thu tang toc khi dong co tat:");
        xe2.tangToc(50);
        System.out.println();
        
        System.out.println("Thu phanh khi dong co tat:");
        xe2.phanh();
        System.out.println();
        
        System.out.println("Thu lai xe khi dong co tat:");
        xe2.laiXe(10);
        System.out.println();
        
        // Test 12: So sánh các xe
        System.out.println("--- TEST 12: THONG KE VA SO SANH ---\n");
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              BANG THONG KE XE TRONG GARA                   ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        
        double tongKm = 0;
        XeHoiImpl xeChayNhieuNhat = xe1;
        
        for (int i = 0; i < gara.length; i++) {
            if (gara[i] instanceof XeHoiImpl) {
                XeHoiImpl xe = (XeHoiImpl) gara[i];
                tongKm += xe.getSoKmDaDi();
                
                if (xe.getSoKmDaDi() > xeChayNhieuNhat.getSoKmDaDi()) {
                    xeChayNhieuNhat = xe;
                }
                
                System.out.println("║ " + String.format("%-20s", xe.getHangXe() + " " + xe.getMauXe()) + 
                                 ": " + String.format("%10.2f km", xe.getSoKmDaDi()) + 
                                 "                  ║");
            }
        }
        
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Tong so km tat ca xe: " + String.format("%38.2f km", tongKm) + " ║");
        System.out.println("║ Trung binh km/xe    : " + String.format("%38.2f km", tongKm/gara.length) + " ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ Xe chay nhieu nhat  : " + String.format("%-37s", 
                          xeChayNhieuNhat.getHangXe() + " " + xeChayNhieuNhat.getMauXe()) + "║");
        System.out.println("║ So km               : " + String.format("%38.2f km", 
                          xeChayNhieuNhat.getSoKmDaDi()) + " ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("           KET THUC CHUONG TRINH");
        System.out.println("           Cam on ban da su dung he thong!");
        System.out.println("════════════════════════════════════════════════════════════");
    }
}