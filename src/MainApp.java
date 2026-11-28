import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {
    static Scanner input = new Scanner(System.in);
    static ArrayList<FoodItem> menu;
    static ArrayList<Order> allOrders;
    static ArrayList<Voucher> vouchers;
    static Admin admin = new Admin("admin", "admin123", "System Admin");
    static int orderCounter = 1;

    public static void main(String[] args) {
        System.out.println("===== Food Ordering & Management System =====");
        
        menu = FileManager.loadMenu();
        allOrders = FileManager.loadOrders();
        vouchers = FileManager.loadVouchers();

        if (menu.isEmpty()) {
            setupDefaultData();
        }
        
        orderCounter = allOrders.size() + 1;

        mainMenu();
    }

    static void setupDefaultData() {
        System.out.println("Setting up menu...");

        menu.add(new FoodItem("BUR01", "Classic Beef Burger", 65.00));
        menu.add(new FoodItem("BUR02", "Cheese Burger", 75.00));
        menu.add(new FoodItem("BUR03", "Double Cheese Burger", 95.00));
        menu.add(new FoodItem("BUR04", "Bacon Burger", 85.00));
        menu.add(new FoodItem("BUR05", "Chicken Burger", 60.00));
        menu.add(new FoodItem("BUR06", "Fish Burger", 70.00));
        menu.add(new FoodItem("SAN01", "Ham & Cheese Sandwich", 55.00));
        menu.add(new FoodItem("SAN02", "Chicken Sandwich", 50.00));
        menu.add(new FoodItem("SAN03", "Egg Sandwich", 40.00));

        menu.add(new FoodItem("SND01", "French Fries", 35.00));
        menu.add(new FoodItem("SND02", "Cheesy Fries", 50.00));
        menu.add(new FoodItem("SND03", "Onion Rings", 45.00));
        menu.add(new FoodItem("SND04", "Mozzarella Sticks", 55.00));
        menu.add(new FoodItem("SND05", "Potato Wedges", 40.00));
        menu.add(new FoodItem("SND06", "Chicken Nuggets (6pcs)", 55.00));
        menu.add(new FoodItem("SND07", "Calamares", 65.00));
        menu.add(new FoodItem("SND08", "Spring Rolls", 35.00));

        menu.add(new FoodItem("CHK01", "Fried Chicken (1pc) w/ Rice", 75.00));
        menu.add(new FoodItem("CHK02", "Fried Chicken (2pcs) w/ Rice", 125.00));
        menu.add(new FoodItem("CHK03", "Chicken Fillet w/ Rice", 85.00));
        menu.add(new FoodItem("CHK04", "Chicken Barbecue w/ Rice", 90.00));
        menu.add(new FoodItem("CHK05", "Chicken Wings (6pcs)", 95.00));
        menu.add(new FoodItem("CHK06", "Spicy Chicken w/ Rice", 80.00));

        menu.add(new FoodItem("RCE01", "Pork Adobo w/ Rice", 85.00));
        menu.add(new FoodItem("RCE02", "Chicken Adobo w/ Rice", 80.00));
        menu.add(new FoodItem("RCE03", "Beef Steak w/ Rice", 95.00));
        menu.add(new FoodItem("RCE04", "Pork Sinigang w/ Rice", 90.00));
        menu.add(new FoodItem("RCE05", "Bangus Sisig w/ Rice", 85.00));
        menu.add(new FoodItem("RCE06", "Pork Sisig w/ Rice", 90.00));
        menu.add(new FoodItem("RCE07", "Tapsilog", 85.00));
        menu.add(new FoodItem("RCE08", "Longsilog", 75.00));
        menu.add(new FoodItem("RCE09", "Hotsilog", 65.00));
        menu.add(new FoodItem("RCE10", "Plain Rice", 15.00));

        menu.add(new FoodItem("PST01", "Spaghetti Bolognese", 85.00));
        menu.add(new FoodItem("PST02", "Creamy Carbonara", 90.00));
        menu.add(new FoodItem("PST03", "Chicken Pasta", 95.00));
        menu.add(new FoodItem("PST04", "Pancit Canton", 65.00));
        menu.add(new FoodItem("PST05", "Pancit Bihon", 60.00));
        menu.add(new FoodItem("PST06", "Lomi", 75.00));

        menu.add(new FoodItem("DSS01", "Ice Cream Cup", 35.00));
        menu.add(new FoodItem("DSS02", "Leche Flan", 45.00));
        menu.add(new FoodItem("DSS03", "Graham Cake Slice", 40.00));
        menu.add(new FoodItem("DSS04", "Mango Float Slice", 45.00));
        menu.add(new FoodItem("DSS05", "Buko Salad", 50.00));

        menu.add(new FoodItem("DRK01", "Iced Tea", 25.00));
        menu.add(new FoodItem("DRK02", "Lemonade", 30.00));
        menu.add(new FoodItem("DRK03", "Soft Drink", 20.00));
        menu.add(new FoodItem("DRK04", "Mineral Water", 15.00));
        menu.add(new FoodItem("DRK05", "Orange Juice", 30.00));
        menu.add(new FoodItem("DRK06", "Mango Shake", 45.00));
        menu.add(new FoodItem("DRK07", "Chocolate Shake", 45.00));
        menu.add(new FoodItem("DRK08", "Hot Coffee", 30.00));

        vouchers.add(new Voucher("SAVE10", 10));
        vouchers.add(new Voucher("WELCOME15", 15));
        vouchers.add(new Voucher("FOOD20", 20));
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("[1] Place an Order");
            System.out.println("[2] Admin Panel");
            System.out.println("[3] Exit");
            System.out.print("Enter choice: ");
            
            try {
                int choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1: placeOrderMenu(); break;
                    case 2: adminPanel(); break;
                    case 3: saveAndExit(); return;
                    default: System.out.println("Invalid choice! Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number only!");
            }
        }
    }

    static void placeOrderMenu() {
        System.out.print("\nEnter your name: ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) name = "Guest";

        Order order = new Order("ORD" + orderCounter++, name);

        while (true) {
            System.out.println("\n---------- MENU ----------");
            for (FoodItem item : menu) {
                System.out.println(item.getDetails());
            }
            System.out.println("---------------------------");
            System.out.print("Enter Item ID to add (or type 'done' to finish): ");
            String choice = input.nextLine().trim();
            
            if (choice.equalsIgnoreCase("done")) break;

            FoodItem selected = null;
            for (FoodItem item : menu) {
                if (item.getItemID().equalsIgnoreCase(choice)) {
                    selected = item;
                    break;
                }
            }

            if (selected != null) {
                System.out.print("Enter quantity: ");
                try {
                    int qty = Integer.parseInt(input.nextLine());
                    if (qty > 0) {
                        order.addItem(selected, qty);
                        System.out.println(" Added " + qty + "x " + selected.getName());
                    } else {
                        System.out.println("Quantity must be at least 1!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                }
            } else {
                System.out.println("Item not found! Try again.");
            }
        }

        if (order.getItems().isEmpty()) {
            System.out.println("No items added. Order cancelled.");
            return;
        }

        System.out.println("\n========== ORDER SUMMARY ==========");
        System.out.println("Customer: " + order.getCustomerName());
        for (int i = 0; i < order.getItems().size(); i++) {
            FoodItem item = order.getItems().get(i);
            int qty = order.getQuantities().get(i);
            System.out.println(item.getName() + " x" + qty + " : ₱" + String.format("%.2f", item.getPrice() * qty));
        }
        System.out.println("-----------------------------------");
        System.out.println("Subtotal: ₱" + String.format("%.2f", order.getSubtotal()));
        
        System.out.print("Enter voucher code (press Enter to skip): ");
        String code = input.nextLine().trim();
        if (!code.isEmpty()) {
            boolean found = false;
            for (Voucher v : vouchers) {
                if (v.isValid(code)) {
                    order.applyVoucher(v);
                    System.out.println("Voucher applied! Discount: ₱" + String.format("%.2f", order.getDiscount()));
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(" Invalid or expired voucher code.");
            }
        }
        
        System.out.println("TOTAL: ₱" + String.format("%.2f", order.getTotal()));
        System.out.print("Confirm order? (y/n): ");
        String confirm = input.nextLine().trim();
        
        if (confirm.equalsIgnoreCase("y")) {
            allOrders.add(order);
            System.out.println("Order confirmed! Order ID: " + order.getOrderID());
        } else {
            System.out.println("Order cancelled.");
        }
    }

    static void adminPanel() {
        System.out.print("\nEnter Admin Password: ");
        String pass = input.nextLine().trim();
        
        if (!admin.login("admin", pass)) {
            System.out.println("Incorrect password! Access denied.");
            return;
        }

        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("[1] View Order Counts");
            System.out.println("[2] View Total Earnings");
            System.out.println("[3] Most & Least Ordered Items");
            System.out.println("[4] View All Orders");
            System.out.println("[5] Logout");
            System.out.print("Enter choice: ");
            
            try {
                int choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1:
                        admin.viewOrderCounts(menu);
                        break;
                    case 2:
                        double total = admin.getTotalEarnings(allOrders);
                        System.out.println("\n Total Earnings: ₱" + String.format("%.2f", total));
                        break;
                    case 3:
                        FoodItem most = admin.getMostOrdered(menu);
                        FoodItem least = admin.getLeastOrdered(menu);
                        System.out.println("\n Most Ordered: " + (most != null ? most.getName() + " (" + most.getOrderCount() + " orders)" : "No data"));
                        System.out.println(" Least Ordered: " + (least != null ? least.getName() + " (" + least.getOrderCount() + " orders)" : "No data"));
                        break;
                    case 4:
                        System.out.println("\n===== ALL ORDERS =====");
                        if (allOrders.isEmpty()) {
                            System.out.println("No orders yet.");
                        } else {
                            for (Order o : allOrders) {
                                System.out.println(o.getOrderID() + " | " + o.getCustomerName() + " | Total: ₱" + String.format("%.2f", o.getTotal()) + " | Voucher: " + o.getVoucherUsed());
                            }
                        }
                        break;
                    case 5:
                        System.out.println("Logged out.");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
            }
        }
    }

    static void saveAndExit() {
        FileManager.saveMenu(menu);
        FileManager.saveOrders(allOrders);
        FileManager.saveVouchers(vouchers);
        System.out.println("\n Data saved. Goodbye!");
    }
}
