package NaamaDrory_TomerFridler;

public class Address {

    private String country;
    private String city;
    private String street;
    private int numberBuilding;

    public Address(String country, String city, String street, int numberBuilding) {
        this.country = country;
        this.city = city;
        this.street = street;
        this.numberBuilding = numberBuilding;
    }

    public String getCountry() {
        return this.country;
    }

    public String getCity() {
        return this.city;
    }

    public String getStreet() {
        return this.street;
    }

    public int getNumberBuilding() {
        return this.numberBuilding;
    }

    public boolean setCountry(String country) {
        this.country = country;
        return true;
    }

    public boolean setCity(String city) {
        this.city = city;
        return true;
    }

    public boolean setStreet(String street) {
        this.street = street;
        return true;
    }

    public boolean setNumberBuilding(int numberBuilding) {
        this.numberBuilding = numberBuilding;
        return true;
    }

    @Override
    public String toString() {
        return "Country:" + this.country + ", City:" + this.city + ", Street:" + this.street + ", NumberBuilding:" + this.numberBuilding;
    }

}

