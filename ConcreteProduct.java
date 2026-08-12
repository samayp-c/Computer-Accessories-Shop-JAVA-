public class ConcreteProduct extends Product {
    private String deviceType;
    private String additionalInfo;

    // Constructor
    public ConcreteProduct(int barcode, String brand, String color, ConnectivityType connectivity, int quantityInStock, double originalCost, double retailPrice, ProductCategory category, String deviceType, String additionalInfo) {
        super(barcode, brand, color, connectivity, quantityInStock, originalCost, retailPrice, category);
        this.deviceType = deviceType;
        this.additionalInfo = additionalInfo;
    }

    // Getter methods for deviceType and additionalInfo
    public String getDeviceType() {
        return deviceType;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    // Override toString() method to include deviceType and additionalInfo
    @Override
    public String toString() {
        return String.format("Product: %s, Brand: %s, Color: %s, Retail Price: %.2f, Device Type: %s, Additional Info: %s", getCategory(), getBrand(), getColor(), getRetailPrice(), deviceType, additionalInfo);
    }
}