package HoQuocCuong_Interface;
import java.util.Date;

public interface HoaDon {
    // Hiển thị thông tin chi tiết về hóa đơn
    void hienThiThongTin();
    
    // Tính và áp dụng phí trễ hạn nếu hóa đơn chưa thanh toán
    void tinhPhiTreHan();
    
    // Đánh dấu hóa đơn đã thanh toán
    void danhDauDaThanhToan();
}