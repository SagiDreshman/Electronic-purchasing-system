package NaamaDrory_TomerFridler;

public class Product implements Cloneable {


    private static int serialCounter = 999;
    private int serialNumber;
    private String productName;
    private double productPrice;
    private final eCategory category;


    public enum eCategory {
        Kids, Electronic, Office, Cloth;
    }

    public Product(String productName, double productPrice, eCategory category) {
        this.serialNumber = ++serialCounter;
        this.productName = productName;
        this.productPrice = productPrice;
        this.category = category;
    }

    public int getSerialNumber(){
        return serialNumber;
    }

    public Product(Product another) {
        this.serialNumber = another.serialNumber;
        this.productName = another.productName;
        this.productPrice = another.productPrice;
        this.category = another.category;
    }

    public String getProductName(){
        return this.productName;
    }

    public double getProductPrice(){
        return this.productPrice;
    }

    public eCategory getCategory(){
        return this.category;
    }


    public boolean setProductName(String productName){
       return true;
    }

    public boolean setProductPrice(double productPrice){
        return true;
    }

    public boolean setCategory(){
        return true;
    }

    public boolean setPackingPrice(){
        return true;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static String printCategory() {
        StringBuilder sb = new StringBuilder();
        eCategory[] categories = eCategory.values();
        for (int i = 0; i < categories.length; i++) {
            sb.append((i + 1) + ")" + categories[i].name() + "\n");
        }
        return sb.toString();
    }

    @Override
    public String toString(){
        return
                "Serial number:" + this.serialNumber + "\n" +
                "Product Name:" + this.productName + "\n" +
                "Price:" + this.productPrice + "\n" +
                "Category:" + this.category + "\n";
    }


}