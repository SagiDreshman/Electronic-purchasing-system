package NaamaDrory_TomerFridler;

import java.time.LocalDate;

public class Buyer extends User {

    private Address buyerAddress;
    private Order[] order;
    private int orderCount;
    private Order[] historyOrder;
    private int historyCount;
    private double totalPriceHistory;

    public Buyer(String username, String password, Address buyerAddress) {
        super(username,password);
        this.buyerAddress = buyerAddress;
        this.order = new Order[1];
        this.historyOrder = new Order[1];
        this.orderCount = 0;
        this.historyCount = 0;
        this.totalPriceHistory = 0;
    }

    public Address getBuyerAddress() {
        return this.buyerAddress;
    }

    public boolean setBuyerAddress(Address buyerAddress) {
        this.buyerAddress = buyerAddress;
        return true;
    }

    public boolean setOrderCount(int orderCount){
        this.orderCount = orderCount;
        return true;
    }

    public Order[] getOrder() {
        return this.order;
    }

    public Order[] getHistoryOrders() {
        return this.historyOrder;
    }

    public void addProductToOrder(Product product) {
        if (this.orderCount == this.order.length) {
            extendOrderArray();
        }
        if (this.order[this.orderCount] == null){
            this.order[this.orderCount] = new Order(new Product[] {product}, LocalDate.now());
        }
        else{
            this.order[this.orderCount].addProduct(product);
        }
        this.orderCount++;
    }

    public String toStringToCart(){
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < this.orderCount; i++){
            str.append((i+1) + "-" + this.order[i].printCurrentCart() + "\n");
        }
        return str.toString();
    }
    public void extendOrderArray() {
        Order[] newOrder = new Order[this.order.length * 2];
        for (int i = 0; i < this.order.length; i++) {
            newOrder[i] = this.order[i];
        }
        this.order = newOrder;
    }

    public double checkOut(){
        double totalPrice = calculateTotalPriceHistory();
        for (int i = 0; i < this.orderCount; i++) {
            addOrderToHistory(this.order[i]);
        }
        this.order = new Order[1];
        this.orderCount = 0;
        this.totalPriceHistory = 0;
        return totalPrice;
    }

    public double calculateTotalPriceHistory(){
        double totalPrice = 0.0;
        for (int i = 0; i < this.orderCount; i++){
            Product[] products = this.order[i].getProducts();
            for (Product product: products){
                totalPrice += product.getProductPrice();
                if (product instanceof PackageProduct) {
                    PackageProduct packageProduct = (PackageProduct) product;
                    totalPrice += packageProduct.getPackagePrice();
                }
            }
        }
        this.totalPriceHistory += totalPrice;
        return this.totalPriceHistory;
    }


    public Order[] getHistoryOrder() {
        return this.historyOrder;
    }

    public String toStringHistoryOrder(){
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < this.historyOrder.length; i ++){
            str.append((i+1) + ")" + this.historyOrder[i].toString() + '\n');
        }
        return str.toString();
    }


    public void addOrderToHistory(Order newOrder) {
        if (this.historyOrder[this.historyOrder.length - 1] != null) {
            extendHistoryOrderArray();
        }
        this.historyOrder[this.historyCount++] = newOrder;
    }

    public void extendHistoryOrderArray() {
        Order[] newHistoryOrder = new Order[this.historyOrder.length * 2];
        for (int i = 0; i < this.historyOrder.length; i++) {
            newHistoryOrder[i] = this.historyOrder[i];
        }
        this.historyOrder = newHistoryOrder;
    }

    public void deleteCurrentCart(Buyer buyer){
        this.order = new Order[1];
        this.orderCount = 0;
    }

    public void reanimateHistoryCart(Buyer buyer, int choice) {
        if (buyer != null && choice > 0 && choice <= this.historyCount) {
            Order orderAsk = this.historyOrder[choice - 1];
            if (orderAsk != null) {
                for (Product product : orderAsk.getProducts()) {
                    if (product != null) {
                        try {
                            Product clonedProduct = (Product) product.clone();
                            buyer.addProductToOrder(clonedProduct);
                        } catch (CloneNotSupportedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }



    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("Name:").append(getUsername()).append("\n")
                .append("Address:").append(this.buyerAddress).append("\n")
                .append(this.order[0] == null ? "  No current order\n" : "The current order:\n" + toStringToCart())
                .append(this.historyOrder[0] == null ? "No order history\n" : "The history:\n" + toStringHistoryOrder());

        return str.toString();
    }
}