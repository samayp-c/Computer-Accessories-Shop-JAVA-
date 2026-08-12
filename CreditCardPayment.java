import java.util.Date;

public class CreditCardPayment extends Payment {
    private String cardNumber;
    private String securityCode;

    public CreditCardPayment(double amount, Address fullAddress, String cardNumber, String securityCode) {
        super(amount, fullAddress);
        this.cardNumber = cardNumber;
        this.securityCode = securityCode;
    }

    @Override
    public Receipt processPayment(double amount, Address fullAddress) {
        String paymentDetails = String.format("%.2f paid by Credit Card using %s on %s, and the delivery address is %s",
                                              amount, cardNumber, new Date(), fullAddress);
        return new Receipt(paymentDetails);
    }
}