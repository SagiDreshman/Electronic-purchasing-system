package NaamaDrory_TomerFridler;

import java.time.LocalDate;

public class Order {

    private Product[] products;
    private int productCount;
    private LocalDate orderDay;

    public Order(Product[] products, LocalDate orderDay){
        this.products = products;
        this.productCount = 0;
        this.orderDay = orderDay;
    }

    public Product[] getProducts(){
        return this.products;
    }

    public LocalDate getOrderDay(){
        return this.orderDay;
    }

    public void addProduct(Product product) {
        if (this.productCount == this.products.length) {
            extendProductsArray();
        }
        if (product instanceof PackageProduct){
            this.products[this.productCount++] = new PackageProduct((PackageProduct) product);
        }
        else{
            this.products[this.productCount++] = new Product(product);
        }
    }

    public void extendProductsArray() {
        int newSize = this.products.length * 2;
        Product[] newProducts = new Product[newSize];
        for (int i = 0; i < this.products.length; i++) {
            newProducts[i] = this.products[i];
        }
        this.products = newProducts;
    }

    public String printCurrentCart(){
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < this.products.length; i++) {
            str.append("").append(this.products[i].toString());
        }
        return str.toString();
    }

    @Override
    public String toString() {
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < this.products.length; i++) {
            str.append(" ").append(this.products[i].toString());
        }
        str.append("Order day:" + this.orderDay);
        return str.toString();
    }

}

