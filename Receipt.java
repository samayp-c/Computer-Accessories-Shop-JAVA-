public class Receipt {
    private String paymentDetails;

    public Receipt(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    // Getter for payment details
    public String getPaymentDetails() {
        return paymentDetails;
    }
}