import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Product> products = DataManager.loadProducts();
        if (products.isEmpty()) {

            Product rice = new Product("Rice", "Food", 45000, 20);
            Product milk = new Product("Milk", "Dairy", 2500, 7);
            Product bread = new Product("Bread", "Bakery", 1800, 15);

            products.add(rice);
            products.add(milk);
            products.add(bread);
        }

        boolean running = true;

        while (running) {

            int choice;

            System.out.println("\n===== TAVERO =====");
            System.out.println("1. View all products");
            System.out.println("2. Search for a product");
            System.out.println("3. Add a new product");
            System.out.println("4. Sell a product");
            System.out.println("5. Restock a product");
            System.out.println("6. View sales information");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
                continue;
            }

            // OPTION 1: VIEW ALL PRODUCTS
            if (choice == 1) {

                System.out.println("\n===== ALL PRODUCTS =====");

                for (Product product : products) {
                    System.out.println("Product found: " + product.getName());
                    product.displayProduct();
                    System.out.println("--------------------");
                }
            }

            // OPTION 2: SEARCH PRODUCTS
            if (choice == 2) {

                int searchChoice;

                while (true) {
                    System.out.println("\n===== SEARCH PRODUCTS =====");
                    System.out.println("1. Search by product name");
                    System.out.println("2. Search by category");
                    System.out.print("Choose search method (or 0 to go back): ");

                    if (input.hasNextInt()) {
                        searchChoice = input.nextInt();
                        input.nextLine();

                        if (searchChoice == 0 || searchChoice == 1 || searchChoice == 2) {
                            break;
                        } else {
                            System.out.println("Invalid search method! Choose 1 or 2.");
                        }

                    } else {
                        System.out.println("Invalid input! Enter a number.");
                        input.nextLine();
                    }
                }

                if (searchChoice == 1) {

                    while (true) {

                        System.out.print("Enter product name (or type 0 to go back): ");
                        String searchName = input.nextLine();

                        if (searchName.equals("0")) {
                            break;
                        }

                        boolean found = false;

                        for (Product product : products) {
                            if (product.getName().equalsIgnoreCase(searchName)) {
                                product.displayProduct();
                                found = true;
                                break;
                            }
                        }

                        if (found) {
                            break;
                        } else {
                            System.out.println("Product not found! Try again.");
                        }
                    }

                } else if (searchChoice == 2) {

                    while (true) {

                        System.out.print("Enter category (or type 0 to go back): ");
                        String searchCategory = input.nextLine();

                        if (searchCategory.equals("0")) {
                            break;
                        }

                        boolean found = false;

                        for (Product product : products) {
                            if (product.getCategory().equalsIgnoreCase(searchCategory)) {
                                product.displayProduct();
                                System.out.println("--------------------");
                                found = true;
                            }
                        }

                        if (found) {
                            break;
                        } else {
                            System.out.println("Category not available! Try again.");
                        }
                    }
                }
            }

            // OPTION 3: ADD A NEW PRODUCT
            if (choice == 3) {

                String name;

                while (true) {

                    System.out.print("Enter product name: ");
                    name = input.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Product name cannot be empty!");
                        continue;
                    }

                    boolean duplicate = false;

                    for (Product product : products) {
                        if (product.getName().equalsIgnoreCase(name)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("This product already exists! Enter another name.");
                    } else {
                        break;
                    }
                }

                String category;

                while (true) {

                    System.out.print("Enter product category: ");
                    category = input.nextLine().trim();

                    if (category.matches("[a-zA-Z][a-zA-Z &-]*")) {
                        break;
                    } else {
                        System.out.println("Invalid category! Use letters, spaces, & or hyphens.");
                    }
                }

                double price;

                while (true) {

                    System.out.print("Enter product price: ");

                    if (input.hasNextDouble()) {
                        price = input.nextDouble();
                        input.nextLine();

                        if (Double.isFinite(price) && price > 0) {
                            break;
                        } else {
                            System.out.println("Price must be a valid number greater than zero!");
                        }

                    } else {
                        System.out.println("Invalid price! Enter a number.");
                        input.nextLine();
                    }
                }

                int quantity;

                while (true) {

                    System.out.print("Enter product quantity: ");

                    if (input.hasNextInt()) {
                        quantity = input.nextInt();
                        input.nextLine();

                        if (quantity > 0) {
                            break;
                        } else {
                            System.out.println("Quantity must be greater than zero!");
                        }

                    } else {
                        System.out.println("Invalid quantity! Enter a whole number.");
                        input.nextLine();
                    }
                }

                Product newProduct = new Product(name, category, price, quantity);
                products.add(newProduct);

                DataManager.saveProducts(products);

                System.out.println("Product added successfully!");

            }

            // OPTION 4: SELL A PRODUCT
            if (choice == 4) {

                Product selectedProduct = null;

                while (selectedProduct == null) {

                    System.out.print("Enter product name (or 0 to cancel): ");
                    String name = input.nextLine();

                    if (name.equals("0")) {
                        break;
                    }

                    for (Product product : products) {
                        if (product.getName().equalsIgnoreCase(name)) {
                            selectedProduct = product;
                            break;
                        }
                    }

                    if (selectedProduct == null) {
                        System.out.println("Product not found! Try again.");
                    }
                }

                if (selectedProduct != null) {

                    int amount;

                    while (true) {

                        System.out.print("Enter quantity to sell: ");

                        if (input.hasNextInt()) {
                            amount = input.nextInt();
                            input.nextLine();

                            if (amount > 0 && amount <= selectedProduct.getQuantity()) {
                                break;
                            } else if (amount <= 0) {
                                System.out.println("Quantity must be greater than zero!");
                            } else {
                                System.out.println("Insufficient stock! Available: "
                                        + selectedProduct.getQuantity());
                            }

                        } else {
                            System.out.println("Invalid input! Enter a whole number.");
                            input.nextLine();
                        }
                    }

                    selectedProduct.sellProduct(amount);
                    DataManager.saveProducts(products);
                }
            }

            // OPTION 5: RESTOCK A PRODUCT
            if (choice == 5) {

                Product selectedProduct = null;

                while (selectedProduct == null) {

                    System.out.print("Enter product name (or 0 to cancel): ");
                    String name = input.nextLine();

                    if (name.equals("0")) {
                        break;
                    }

                    for (Product product : products) {
                        if (product.getName().equalsIgnoreCase(name)) {
                            selectedProduct = product;
                            break;
                        }
                    }

                    if (selectedProduct == null) {
                        System.out.println("Product not found! Try again.");
                    }
                }

                if (selectedProduct != null) {

                    int amount;

                    while (true) {

                        System.out.print("Enter quantity to restock: ");

                        if (input.hasNextInt()) {
                            amount = input.nextInt();
                            input.nextLine();

                            if (amount > 0) {
                                break;
                            } else {
                                System.out.println("Quantity must be greater than zero!");
                            }

                        } else {
                            System.out.println("Invalid input! Enter a whole number.");
                            input.nextLine();
                        }
                    }

                    selectedProduct.restockProduct(amount);
                    DataManager.saveProducts(products);
                }
            }

            // OPTION 6: SALES REPORT
            if (choice == 6) {

                double totalSales = 0;

                System.out.println("\n===== TAVERO SALES REPORT =====");

                for (Product product : products) {

                    System.out.println("Product: " + product.getName());
                    System.out.println("Units sold: " + product.getTotalSold());
                    System.out.println("Revenue: " + product.getTotalRevenue());
                    System.out.println("--------------------------");

                    totalSales += product.getTotalRevenue();
                }

                System.out.println("TOTAL REVENUE: " + totalSales);
                System.out.println("==============================");
            }

            // OPTION 7: EXIT
            if (choice == 7) {
                DataManager.saveProducts(products);
                running = false;
                System.out.println("Thank you for using TAVERO!");
            }
            if (choice < 1 || choice > 7) {
                System.out.println("Invalid menu option! Choose between 1 and 7.");
            }
        }

        input.close();
    }
}
