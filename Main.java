package NaamaDrory_TomerFridler;
//Naama Drory 322573494 and Tomer Fridler 208126615 (both in Keren Kalif class)

import NaamaDrory_TomerFridler.Exceptions.*;
import NaamaDrory_TomerFridler.ExceptionInput.*;

import java.util.InputMismatchException;
import java.util.Scanner;

import static NaamaDrory_TomerFridler.ExceptionInput.checkIsDouble;
import static NaamaDrory_TomerFridler.ExceptionInput.checkIsString;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    Administer administer = new Administer();

    public static void main(String[] args) {
        Main mainProgram = new Main();
        mainProgram.runMenu();
    }

    public void runMenu() {
        int choice;
        boolean quit = false;
        System.out.println("Welcome to the menu");
        do {
            try {
                System.out.println("Please select one of the following options:");
                System.out.println("0 - exit");
                System.out.println("1 - add a seller");
                System.out.println("2 - add a customer");
                System.out.println("3 - add a product to seller");
                System.out.println("4 - add a product to customer");
                System.out.println("5 - order payment for customer");
                System.out.println("6 - show all customer's details");
                System.out.println("7 - show all seller's details");
                System.out.println("8 - show all seller's products");
                System.out.println("9 - creat new cart from one of the current cart");
                System.out.println("Please enter your choice");
                choice = scanner.nextInt();

                switch (choice) {
                    case 0:
                        quit = true;
                        System.out.println("Have a nice day");
                        break;
                    case 1:
                        addSeller(administer);
                        break;
                    case 2:
                        addBuyer(administer);
                        break;
                    case 3:
                        try{
                            addProductToSeller(administer);
                            break;
                        }catch (ExceptionNoSeller e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 4:
                        try{
                            addProductToBuyer(administer);
                            break;
                        }catch (ExceptionNoBuyer | ExceptionNoProduct e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 5:
                        try{
                            checkOutBuyer(administer);
                            break;
                        }catch (ExceptionNoBuyer e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 6:
                        try{
                            printBuyers(administer);
                            break;
                        }catch (ExceptionNoBuyer e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 7:
                        try{
                            printSellers(administer);
                            break;
                        }catch (ExceptionNoSeller e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 8:
                        try{
                            printProductSellerByCategory(administer);
                            break;
                        }catch (ExceptionNoProduct | ExceptionNoSeller e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    case 9:
                        try{
                            createCartFromCurrent(administer);
                            break;
                        }catch(ExceptionNoBuyer e){
                            System.out.println(e.getMessage());
                            break;
                        }
                    default:
                        System.out.println("Invalid choice, please try again");
                }
            } catch (Exception e) {
                System.out.println("Invalid choice, please try again");
                scanner.next();
            }
        } while (!quit);
    }

    public static void addSeller(Administer administer) {
        scanner.nextLine();
        System.out.println("Enter your username");
        String username = scanner.nextLine();

        while (administer.isExistSeller(username) || (administer.isExistBuyer(username))) {
            System.out.println("This username is already taken, please try again");
            username = scanner.nextLine();
        }

        while (!checkIsString(username)){
            System.out.println("Incorrect value, please try again with english letters and numbers");
            username = scanner.nextLine();
        }

        System.out.println("Enter your password");
        String password = scanner.nextLine();

        Seller seller = new Seller(username, password);
        administer.addSeller(seller);
        System.out.println("This seller add successfully");
    }


    public static void addBuyer(Administer administer) {
        scanner.nextLine();
        System.out.println("Enter your username");
        String usernameBuyer = scanner.nextLine();

        while (administer.isExistBuyer(usernameBuyer) || (administer.isExistSeller(usernameBuyer))) {
            System.out.println("This username is already taken, please try another username");
            usernameBuyer = scanner.nextLine();
        }

        while (!checkIsString(usernameBuyer)){
            System.out.println("Incorrect value, please try again with english letters and numbers");
            usernameBuyer = scanner.nextLine();
        }


        System.out.println("Enter your password");
        String passwordBuyer = scanner.nextLine();

        System.out.println("Enter your country");
        String country = scanner.nextLine();

        System.out.println("Enter your city");
        String city = scanner.nextLine();

        System.out.println("Enter your street");
        String street = scanner.nextLine();

        System.out.println("Enter your building number");
        int buildingNum;
        while (true) {
            try {
                buildingNum = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only.");
            }
        }

        Address address = new Address(country, city, street, buildingNum);

        Buyer buyer = new Buyer(usernameBuyer, passwordBuyer, address);
        administer.addBuyer(buyer);
        System.out.println("This buyer added successfully");
    }


    public static void addProductToSeller(Administer administer) throws ExceptionNoSeller {
        scanner.nextLine();
        if (administer.getSellerCount() == 0) {
            throw new ExceptionNoSeller();
        }else{
            System.out.println("Enter the seller's username from this list:");
            System.out.println(administer.printSellerUsername());
            String sellerUsername = scanner.nextLine();
            while (!checkIsString(sellerUsername)) {
                System.out.println("Incorrect value, please try again with english letters and numbers");
                sellerUsername = scanner.nextLine();
            }

            while (!administer.isExistSeller(sellerUsername)) {
                System.out.println("This username is not exist, please try another username");
                sellerUsername = scanner.nextLine();
            }

            System.out.println("Enter the product name:");
            String productName = scanner.nextLine();
            while (!checkIsString(productName)) {
                System.out.println("Incorrect value, please try again with english letters and numbers");
                productName = scanner.nextLine();
            }

            System.out.println("Enter the product price:");
            String productPrice = scanner.nextLine();
            while (!checkIsDouble(productPrice)) {
                System.out.println("Incorrect value, please try again with only numbers");
                productPrice = scanner.nextLine();
            }
            double newPrice = Double.parseDouble(productPrice);

            System.out.println("Choose the name of the category from these options:");
            System.out.println(administer.printCategories());
            boolean validAnswer = false;
            Product.eCategory theCategory = null;
            while (!validAnswer) {
                try {
                    theCategory = Product.eCategory.valueOf(scanner.nextLine());
                    validAnswer = true;
                } catch (IllegalArgumentException e) {
                    System.out.println("Wrong input category, please try again");
                }
            }

            System.out.println("Do you want special packing? press yes/no");
            String answer = scanner.nextLine();
            Product product;
            while (!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no")) {
                System.out.println("Invalid input, you need to write yes/no only");
                answer = scanner.nextLine();
            }
            if (answer.equalsIgnoreCase("yes")) {
                System.out.println("Enter the packing price");
                String packaging = scanner.nextLine();
                while (!checkIsDouble(packaging)) {
                    System.out.println("This is incorrect value, please try again with numbers only");
                    packaging = scanner.nextLine();
                }
                double pack = Double.parseDouble(packaging);
                product = new PackageProduct(productName, newPrice, theCategory, pack);
            } else {
                product = new Product(productName, newPrice, theCategory);
            }
            administer.addProductToSeller(sellerUsername, product);
            System.out.println("Product add to the seller successfully");
        }
    }


    public static void addProductToBuyer(Administer administer) throws ExceptionNoBuyer, ExceptionNoProduct, ExceptionNoSeller {
        scanner.nextLine();
        if (administer.getBuyerCount() == 0) {
            throw new ExceptionNoBuyer();
        } else if (administer.getSellerCount() == 0) {
            throw new ExceptionNoSeller();
        } else{
            System.out.println("Enter the buyer's username from this list:");
            System.out.println(administer.printBuyerUsername());
            String buyerUsername = scanner.nextLine();

            while (!administer.isExistBuyer(buyerUsername)) {
                System.out.println("Buyer not found, please try again:");
                buyerUsername = scanner.nextLine();
            }

            while (!checkIsString(buyerUsername)){
                System.out.println("Incorrect value, please try again with english letters and numbers");
                buyerUsername = scanner.nextLine();
            }


            System.out.println("Enter the seller's username from this list:");
            System.out.println(administer.printSellerUsername());
            String sellerUsername = scanner.nextLine();

            while (!administer.isExistSeller(sellerUsername)) {
                System.out.println("Seller not found, please try again:");
                sellerUsername = scanner.nextLine();
            }

            Seller seller = administer.getSellerByUsername(sellerUsername);
            System.out.println("These are the seller's products:");
            if (seller.getProducts()[0] != null) {
                for (Product product : seller.getProducts()) {
                    System.out.println(product.getProductName() + " - " + product.getProductPrice());
                }
                Product productToBuy = null;
                boolean productFound = false;

                while (!productFound) {
                    System.out.println("Enter the name of the product you want to buy:");
                    String productName = scanner.nextLine();
                    while (!checkIsString(productName)){
                        System.out.println("Incorrect value, please try again with english letters and numbers");
                        productName = scanner.nextLine();
                    }

                    for (Product product : seller.getProducts()) {
                        if (product.getProductName().equalsIgnoreCase(productName)) {
                            productToBuy = product;
                            productFound = true;
                            break;
                        }
                    }

                    if (!productFound) {
                        System.out.println("Product not found in seller's list, please try again");
                    }
                }
                Buyer buyer = administer.getBuyerByUsername(buyerUsername);
                buyer.addProductToOrder(productToBuy);
                System.out.println("Product add to buyer's order successfully");
            } else {
                throw new ExceptionNoProduct();
            }

        }

    }

    public static void checkOutBuyer(Administer administer) throws ExceptionNoBuyer{
        scanner.nextLine();
        if (administer.getBuyerCount() == 0) {
            throw new ExceptionNoBuyer();
        } else {
            System.out.println("Enter the username you want to buy for from the list");
            System.out.println(administer.printBuyerUsername());
            String buyerUsername = scanner.nextLine();

            while (!administer.isExistBuyer(buyerUsername)) {
                System.out.println("Buyer not found, please try again");
                buyerUsername = scanner.nextLine();
            }
            Buyer buyer = administer.getBuyerByUsername(buyerUsername);
            if (buyer.getOrder() == null || buyer.getOrder()[0] == null) {
                System.out.println("There is nothing in the cart");
            } else {
                System.out.println("This is the price:" + buyer.checkOut());
            }
        }

    }

    public static void printBuyers(Administer administer) throws ExceptionNoBuyer {
        System.out.println(administer.printAllBuyer());
    }

    public static void printSellers(Administer administer) throws ExceptionNoSeller{
        System.out.println(administer.printAllSeller());
    }

    public static void printProductSellerByCategory(Administer administer) throws ExceptionNoSeller, ExceptionNoProduct {
        if (!administer.areThereAnyProducts()) {
            throw new ExceptionNoProduct();
        } if (administer.getSellerCount() == 0) {
            throw new ExceptionNoSeller();
        }
        else{
            scanner.nextLine();
            System.out.println("choose the name of the category from this options you want to print");
            System.out.println(administer.printCategories());
            boolean validAnswer = false;
            Product.eCategory theCategory = null;
            while(!validAnswer){
                try{
                    theCategory = Product.eCategory.valueOf(scanner.nextLine().trim());
                    validAnswer = true;
                }catch (IllegalArgumentException e){
                    System.out.println("Wrong input category, please try again");
                }
            }
            System.out.println(administer.printProductsByCategory(theCategory));
        }
    }


    public static void createCartFromCurrent(Administer administer) throws ExceptionNoBuyer {
        if (administer.getBuyerCount() == 0) {
            throw new ExceptionNoBuyer();
        } else {
            scanner.nextLine();
            System.out.println("Enter your username");
            System.out.println(administer.printBuyerUsername());
            String buyerUsername = scanner.nextLine();

            while (!administer.isExistBuyer(buyerUsername)) {
                System.out.println("Buyer not found, please try again");
                buyerUsername = scanner.nextLine();
            }

            Buyer buyer = administer.getBuyerByUsername(buyerUsername);
            if (buyer.getHistoryOrder() == null || buyer.getHistoryOrder().length == 0 || buyer.getHistoryOrder()[0] == null) {
                System.out.println("There is nothing in the history cart");
            } else {
                System.out.println("The history orders:");
                System.out.println(buyer.toStringHistoryOrder());
                System.out.println("Enter the number of the history cart you want to reanimate");
                int index = scanner.nextInt();
                scanner.nextLine();

                if (administer.isCurrentCartEmpty(buyer)) {
                    buyer.reanimateHistoryCart(buyer, index);
                    System.out.println("This order was added successfully");
                } else {
                    System.out.println("Do you want to replace the current cart with this new order? Enter 1 for yes, 0 for no:");
                    int answer;
                    while (true) {
                        try {
                            answer = Integer.parseInt(scanner.nextLine());
                            if (answer == 0){
                                buyer.reanimateHistoryCart(buyer, index);
                                System.out.println("This order was added successfully");
                                break;
                            } if (answer == 1){
                                buyer.deleteCurrentCart(buyer);
                                buyer.reanimateHistoryCart(buyer, index);
                                System.out.println("This order was added successfully");
                                break;
                            }else {
                                System.out.println("Invalid input. Please enter 0 or 1 only");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Please enter numbers only");
                        }
                    }
                }
            }

        }
    }


}