public abstract class Payment implements PaymentMethod {
    protected double amount;
    protected Address fullAddress;

    public Payment(double amount, Address fullAddress) {
        this.amount = amount;
        this.fullAddress = fullAddress;
    }

    // Getter for amount
    public double getAmount() {
        return amount;
    }

    // Getter for full address
    public Address getFullAddress() {
        return fullAddress;
    }
}