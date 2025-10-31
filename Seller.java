package NaamaDrory_TomerFridler;

public class Seller extends User {

    private Product[] products;
    private int productCount;

    public Seller(String username, String password) {
        super(username,password);
        this.products = new Product[1];
        this.productCount = 0;
    }

    public Product[] getProducts(){
        return this.products;
    }

    public int getProductCount(){
        return this.productCount;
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
        System.arraycopy(this.products, 0, newProducts, 0, this.products.length);
        this.products = newProducts;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("Name: ").append(getUsername()).append('\n');
        str.append("Password: ").append(getPassword()).append('\n');
        for (int i = 0; i < this.productCount; i++) {
            str.append((i + 1)).append(")").append(this.products[i].toString()).append('\n');
        }
        return str.toString();
    }}

