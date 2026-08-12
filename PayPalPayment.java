import java.util.Date;

public class PayPalPayment extends Payment {
    private String customerEmail;

    public PayPalPayment(double amount, Address fullAddress, String customerEmail) {
        super(amount, fullAddress);
        this.customerEmail = customerEmail;
    }

    @Override
    public Receipt processPayment(double amount, Address fullAddress) {
        String paymentDetails = String.format("%.2f paid by PayPal using %s on %s, and the delivery address is %s",
                                              amount, customerEmail, new Date(), fullAddress);
        return new Receipt(paymentDetails);
    }
}