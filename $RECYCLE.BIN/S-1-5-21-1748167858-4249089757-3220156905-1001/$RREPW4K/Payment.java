import java.util.Date;

public class Payment {
    protected double amount;
    protected String method;
    protected Date date;
    protected String status;
    protected String description;

    public Payment(double amount, String method, Date date, String description) {
        this.amount = amount;
        this.method = method;
        this.date = date;
        this.description = description;
        this.status = "Pending";
    }

    // Phương thức pay() có thể override
    public void pay() {
        status = "Paid";
        System.out.println("Payment of " + amount + " completed using " + method);
    }

    public void refund() {
        if (status.equals("Paid")) {
            status = "Refunded";
            System.out.println("Payment of " + amount + " refunded.");
        } else {
            System.out.println("Cannot refund, payment not completed.");
        }
    }

    public String getStatus() {
        return status;
    }

    public void inThongTin() {
        System.out.println("Amount: " + amount);
        System.out.println("Method: " + method);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
        System.out.println("Description: " + description);
    }
}

// Lớp con CreditCardPayment (override pay)
class CreditCardPayment extends Payment {
    public CreditCardPayment(double amount, Date date, String description) {
        super(amount, "Credit Card", date, description);
    }

    @Override
    public void pay() {
        status = "Paid";
        System.out.println("Credit card payment of " + amount + " completed.");
    }
}
