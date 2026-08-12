public class Address {
    private String houseNumber;
    private String postcode;
    private String city;

    public Address(String houseNumber, String postcode, String city) {
        this.houseNumber = houseNumber;
        this.postcode = postcode;
        this.city = city;
    }

    // Getters for address components
    public String getHouseNumber() {
        return houseNumber;
    }

    public String getPostcode() {
        return postcode;
    }

    public String getCity() {
        return city;
    }

    // Override toString method to display full address
    @Override
    public String toString() {
        return houseNumber + ", " + postcode + ", " + city;
    }
}