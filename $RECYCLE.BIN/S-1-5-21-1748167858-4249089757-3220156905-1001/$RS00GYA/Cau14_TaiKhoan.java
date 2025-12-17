package Lab06_QuocCuong;

public class Cau14_TaiKhoan {
    private String username;
    private String password;
    private String role;
    private String email;
    private boolean trangThai;

    public Cau14_TaiKhoan(String username, String password, String role, String email, boolean trangThai) {
        this.username = username;
        setPassword(password);
        this.role = role;
        this.email = email;
        this.trangThai = trangThai;
    }

    public String getUsername(){ return username; }

    public void setPassword(String password){
        if(password != null && password.length() >= 6) this.password = password;
        else System.out.println("Mật khẩu phải >= 6 ký tự");
    }

    public boolean login(String u, String p){
        if(!trangThai) return false;
        return username.equals(u) && password.equals(p);
    }

    public void logout(){ this.trangThai = false; }
    public String getStatus(){ return trangThai ? "Active":"Inactive"; }

    public void inThongTin(){
        System.out.printf("User: %s | Role: %s | Email: %s | Status: %s%n", username, role, email, getStatus());
    }

    public static void main(String[] args) {
        Cau14_TaiKhoan tk = new Cau14_TaiKhoan("user1","pass123","admin","user1@mail.com",true);
        System.out.println("Login ok? " + tk.login("user1","pass123"));
        tk.inThongTin();
        tk.logout();
        tk.inThongTin();
    }
}
