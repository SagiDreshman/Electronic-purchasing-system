package NaamaDrory_TomerFridler;

public class PackageProduct extends Product{
    private double packagePrice;

    public PackageProduct(String productName, double productPrice, eCategory category, double packagePrice) {
        super (productName,productPrice,category);
        this.packagePrice = packagePrice;
    }

    public PackageProduct( PackageProduct other){
        super(other);
        this.packagePrice = other.packagePrice;
    }

    public double getPackagePrice(){
        return this.packagePrice;
    }

    public boolean setPackagePrice(){
        return true;
    }

    public double totalPrice(){
        return super.getProductPrice() + this.packagePrice;
    }

    @Override
    public String toString(){
        return super.toString() +"Special packing price:" +  this.packagePrice +"\n" +
                "The total price is:" + totalPrice();
    }

}
