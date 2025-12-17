
abstract class Payment {
    protected double amount;
    public Payment(double amount){ this.amount = amount; }
    public abstract boolean pay();
    public boolean refund(){ System.out.println("Refund not implemented"); return false; }
}

class Cash extends Payment {
    public Cash(double amount){ super(amount); }
    public boolean pay(){ System.out.println("Paid cash: " + amount); return true; }
}

class CreditCard extends Payment {
    private String cardNumber;
    public CreditCard(double amount,String card){ super(amount); this.cardNumber = card; }
    public boolean pay(){ System.out.println("Charged card " + cardNumber + " for " + amount); return true; }
    public boolean refund(){ System.out.println("Refund to card " + cardNumber); return true; }
}

class EWallet extends Payment {
    private String account;
    public EWallet(double amount,String acc){ super(amount); this.account = acc; }
    public boolean pay(){ System.out.println("Paid via e-wallet " + account + " : " + amount); return true; }
}

public class Bai20_Payment {
    public static void main(String[] args){
        Payment p1 = new Cash(50000);
        Payment p2 = new CreditCard(120000, "4111-xxxx-xxxx-1111");
        Payment p3 = new EWallet(20000, "user@ewallet");
        p1.pay(); p2.pay(); p3.pay();
        p2.refund();
    }
}
