
public class Bai14_TaiKhoanSecure {
    private String username;
    private String password; // never printed

    public Bai14_TaiKhoanSecure(String username, String password){
        this.username = username;
        setPassword(password);
    }

    public boolean setPassword(String password){
        if(password != null && password.length() >= 6){ this.password = password; return true; }
        return false;
    }

    public boolean login(String username, String password){
        return this.username.equals(username) && this.password.equals(password);
    }

    @Override public String toString(){ return "User: " + username; }

    public static void main(String[] args){
        Bai14_TaiKhoanSecure acc = new Bai14_TaiKhoanSecure("user1","pass12");
        System.out.println(acc);
        System.out.println("Login thành công: " + acc.login("user1","pass12"));
    }
}
