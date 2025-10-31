package NaamaDrory_TomerFridler;

import java.util.Arrays;

import NaamaDrory_TomerFridler.Exceptions.ExceptionNoBuyer;
import NaamaDrory_TomerFridler.Exceptions.ExceptionNoProduct;
import NaamaDrory_TomerFridler.Exceptions.ExceptionNoSeller;
import NaamaDrory_TomerFridler.Sorted.*;
public class Administer {

    private Seller[] sellers = new Seller[1];
    private int sellerCount = 0;
    private Buyer[] buyers = new Buyer[1];
    private int buyerCount = 0;

    public Seller[] getSellers() {
        return this.sellers;
    }

    public Buyer[] getBuyers() {
        return this.buyers;
    }

    public int getSellerCount() {
        return this.sellerCount;
    }

    public int getBuyerCount() {
        return this.buyerCount;
    }

    public void addSeller(Seller seller) {
        String usernameSeller = seller.getUsername();
        String passwordSeller = seller.getPassword();
        this.sellers = extendSeller(this.sellers, this.sellerCount);
        this.sellers[this.sellerCount] = new Seller(usernameSeller, passwordSeller);
        this.sellerCount++;
    }

    public void addBuyer(Buyer buyer) {
        String usernameBuyer = buyer.getUsername();
        String passwordBuyer = buyer.getPassword();
        Address address = buyer.getBuyerAddress();
        this.buyers = extendBuyer(this.buyers, this.buyerCount);
        this.buyers[this.buyerCount] = new Buyer(usernameBuyer, passwordBuyer, address);
        this.buyerCount++;
    }

    public static Seller[] extendSeller(Seller[] sellers, int sellerCount) {
        if (sellerCount == sellers.length) {
            int newSize = sellerCount * 2;
            newSize = Math.max(2, newSize);
            Seller[] temp = new Seller[newSize];
            for (int i = 0; i < sellers.length; i++) {
                temp[i] = sellers[i];
            }
            sellers = temp;
        }
        return sellers;
    }

    public static Buyer[] extendBuyer(Buyer[] buyers, int buyerCount) {
        if (buyerCount == buyers.length) {
            int newSize = buyerCount * 2;
            newSize = Math.max(2, newSize);
            Buyer[] temp = new Buyer[newSize];
            for (int i = 0; i < buyers.length; i++) {
                temp[i] = buyers[i];
            }
            buyers = temp;
        }
        return buyers;
    }

    public boolean isExistSeller(String username) {
        for (Seller seller : this.sellers) {
            if (seller != null && seller.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public boolean isExistBuyer(String username) {
        for (Buyer buyer : this.buyers) {
            if (buyer != null && buyer.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public void addProductToSeller(String username,Product product) {
        Seller seller = getSellerByUsername(username);
        seller.addProduct(product);
    }


    public Seller getSellerByUsername(String username) {
        for (Seller seller : this.sellers) {
            if (seller != null && seller.getUsername().equalsIgnoreCase(username)) {
                return seller;
            }
        }
        return null;
    }

    public Buyer getBuyerByUsername(String username) {
        for (Buyer buyer : this.buyers) {
            if (buyer != null && buyer.getUsername().equalsIgnoreCase(username)) {
                return buyer;
            }
        }
        return null;
    }

    public String printAllSeller() {
        Arrays.sort(this.sellers, 0, this.sellerCount, new SortedSellers());
        StringBuffer str = new StringBuffer("List of all sellers:\n");
        for (int i = 0; i < this.sellerCount; i++) {
            str.append((i + 1) + ") " + this.sellers[i].toString() + '\n');
        }
        if (str.toString().equals("List of all sellers:\n")) {
            return "There is no sellers";
        }
        return str.toString();
    }



    public String printAllBuyer() throws ExceptionNoBuyer {
        Arrays.sort(this.buyers,0,this.buyerCount,new SortedBuyers());
        StringBuffer str = new StringBuffer("List of all buyers:\n");
        for (int i = 0; i < this.buyerCount; i++) {
            str.append((i + 1) + ") " + this.buyers[i].toString() + '\n');
        }
        if (str.toString().equals("List of all buyers:\n")) {
             throw new ExceptionNoBuyer();
        }
        return str.toString();
    }



    public String printBuyerUsername() throws ExceptionNoBuyer {
        StringBuffer str = new StringBuffer("List of all buyers:\n");
        for (int i = 0; i < this.buyerCount; i++) {
            str.append((i + 1) + ") " + this.buyers[i].getUsername() + '\n');
        }
        if (str.toString().equals("List of all buyers:\n")) {
            throw new ExceptionNoBuyer();
        }
        return str.toString();
    }

    public String printSellerUsername() throws ExceptionNoSeller {
        StringBuffer str = new StringBuffer("List of all sellers:\n");
        for (int i = 0; i < this.sellerCount; i++) {
            str.append((i + 1) + ") " + this.sellers[i].getUsername() + '\n');
        }
        if (str.toString().equals("List of all sellers:\n")) {
            throw new ExceptionNoSeller();
        }
        return str.toString();
    }

    public String printProductsByCategory(Product.eCategory category) throws ExceptionNoProduct {
        StringBuffer str = new StringBuffer();
        boolean foundProducts = false;

        for (Seller seller : this.sellers) {
            if (seller != null) {
                for (Product product : seller.getProducts()) {
                    if (product != null && product.getCategory() == category) {
                        if (!foundProducts) {
                            str.append("Products by category:\n");
                            foundProducts = true;
                        }
                        str.append(product.toString()).append("\n");
                    }
                }
            }
        }
        if (!foundProducts) {
            throw new ExceptionNoProduct();
        }
        return str.toString();
    }

    public boolean areThereAnyProducts() {
        boolean answer = false;
        for (Seller seller : this.sellers) {
            if (seller != null && seller.getProducts() != null) {
                for (Product product : seller.getProducts()) {
                    if (product != null) {
                        answer = true;
                    }
                }
            }
        }
        return answer;
    }


    public boolean isCurrentCartEmpty(Buyer buyer){
        if (buyer.getOrder() == null || buyer.getOrder().length == 0){
            return true;
        }
        for (Order order : buyer.getOrder()){
            if (order != null){
                return false;
            }
        }
        return true;
    }

    public String printCategories(){
        return Product.printCategory();
    }


}





