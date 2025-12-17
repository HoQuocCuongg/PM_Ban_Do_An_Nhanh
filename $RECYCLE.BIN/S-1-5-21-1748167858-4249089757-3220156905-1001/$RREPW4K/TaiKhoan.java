public class TaiKhoan {
    // Thuộc tính private để bảo mật
    private String username;
    private String password;
    private String role;
    private String email;
    private boolean trangThai; // true = đang đăng nhập, false = đăng xuất

    // Constructor
    public TaiKhoan(String username, String password, String role, String email) {
        this.username = username;
        setPassword(password); // dùng setter để kiểm tra độ dài
        this.role = role;
        this.email = email;
        this.trangThai = false; // mặc định chưa đăng nhập
    }

    // Setter password (>= 6 ký tự)
    public void setPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.password = password;
        } else {
            System.out.println("Mật khẩu phải có ít nhất 6 ký tự. Không cập nhật.");
        }
    }

    // Getter nếu cần
    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public boolean getTrangThai() {
        return trangThai;
    }

    // Phương thức login
    public void login(String passwordNhap) {
        if (this.password.equals(passwordNhap)) {
            trangThai = true;
            System.out.println(username + " đã đăng nhập thành công.");
        } else {
            System.out
