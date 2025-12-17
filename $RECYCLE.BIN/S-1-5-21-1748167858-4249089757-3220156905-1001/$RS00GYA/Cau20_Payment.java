package Lab06_QuocCuong;

public class Cau20_Payment {
    protected double amount;
    protected String method;
    protected String date;
    protected String status;
    protected String description;

    public Cau20_Payment(double amount, String method, String date, String description){
        this.amount = amount; this.method = method; this.date = date; this.description = description;
        this.status = "Pending";
    }

    public void pay(){
        status="Paid";
        System.out.println("Thanh toán " + amount + " bằng " + method);
    }

    public void refund(){
        if(status.equals("Paid")){ status="Refunded"; System.out.println("Hoàn tiền " + amount); }
        else System.out.println("Không thể hoàn tiền, trạng thái: " + status);
    }

    public String getStatus(){ return status; }
    public void inThongTin(){ System.out.printf("%s | %.0f | %s | %s%n", method, amount, date, status); }

    // --- Các lớp con ---
    static class Cash extends Cau20_Payment {
        public Cash(double amount, String date, String desc){ super(amount,"Cash",date,desc); }
        @Override public void pay(){ status="Paid"; System.out.println("Thanh toán tiền mặt: " + amount); }
    }

    static class CreditCard extends Cau20_Payment {
        private String cardNumber;
        public CreditCard(double amount, String date, String desc, String cardNumber){
            super(amount,"CreditCard",date,desc); this.cardNumber = cardNumber;
        }
        @Override public void pay(){ status="Paid"; System.out.println("Thanh toán bằng thẻ: ****" + cardNumber.substring(cardNumber.length()-4)); }
    }

    static class EWallet extends Cau20_Payment {
        private String walletId;
        public EWallet(double amount, String date, String desc, String walletId){
            super(amount,"EWallet",date,desc); this.walletId = walletId;
        }
        @Override public void pay(){ status="Paid"; System.out.println("Thanh toán bằng ví: " + walletId); }
    }

    public static void main(String[] args){
        Cau20_Payment p1 = new Cash(100000,"2025-11-22","Mua hàng");
        p1.pay(); p1.inThongTin();
        Cau20_Payment p2 = new CreditCard(250000,"2025-11-22","Đặt cọc","1234567890123456");
        p2.pay(); p2.inThongTin();
        Cau20_Payment p3 = new EWallet(50000,"2025-11-22","Thanh toán QR","WALLET123");
        p3.pay(); p3.inThongTin();
    }
}
