import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {
    private static final String MENU_FILE = "menu_data.txt";
    private static final String ORDERS_FILE = "orders_data.txt";
    private static final String VOUCHERS_FILE = "vouchers_data.txt";

    public static void saveMenu(ArrayList<FoodItem> menu) {
        try {
            FileWriter w = new FileWriter(MENU_FILE);
            for (FoodItem item : menu) {
                w.write(item.getItemID() + "|" + item.getName() + "|" 
                        + item.getPrice() + "|" + item.getOrderCount() + "\n");
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving menu: " + e.getMessage());
        }
    }

    public static ArrayList<FoodItem> loadMenu() {
        ArrayList<FoodItem> menu = new ArrayList<>();
        File f = new File(MENU_FILE);
        if (!f.exists()) return menu;
        try {
            Scanner r = new Scanner(f);
            while (r.hasNextLine()) {
                String[] p = r.nextLine().split("\\|");
                if (p.length == 4) {
                    FoodItem item = new FoodItem(p[0], p[1], Double.parseDouble(p[2]));
                    item.setOrderCount(Integer.parseInt(p[3]));
                    menu.add(item);
                }
            }
            r.close();
        } catch (Exception e) {
            System.out.println("Error loading menu: " + e.getMessage());
        }
        return menu;
    }

    public static void saveOrders(ArrayList<Order> orders) {
        try {
            FileWriter w = new FileWriter(ORDERS_FILE);
            for (Order o : orders) w.write(o.toFileString() + "\n");
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    public static ArrayList<Order> loadOrders() {
        ArrayList<Order> orders = new ArrayList<>();
        File f = new File(ORDERS_FILE);
        if (!f.exists()) return orders;
        try {
            Scanner r = new Scanner(f);
            while (r.hasNextLine()) {
                Order o = Order.fromFileString(r.nextLine());
                if (o != null) orders.add(o);
            }
            r.close();
        } catch (Exception e) {
            System.out.println("Error loading orders: " + e.getMessage());
        }
        return orders;
    }

    public static void saveVouchers(ArrayList<Voucher> vouchers) {
        try {
            FileWriter w = new FileWriter(VOUCHERS_FILE);
            for (Voucher v : vouchers) {
                w.write(v.getCode() + "|" + v.getDiscountPercent() + "|" + v.isActive() + "\n");
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving vouchers: " + e.getMessage());
        }
    }

    public static ArrayList<Voucher> loadVouchers() {
        ArrayList<Voucher> vouchers = new ArrayList<>();
        File f = new File(VOUCHERS_FILE);
        if (!f.exists()) return vouchers;
        try {
            Scanner r = new Scanner(f);
            while (r.hasNextLine()) {
                String[] p = r.nextLine().split("\\|");
                if (p.length == 3) {
                    Voucher v = new Voucher(p[0], Double.parseDouble(p[1]));
                    if (!Boolean.parseBoolean(p[2])) v.deactivate();
                    vouchers.add(v);
                }
            }
            r.close();
        } catch (Exception e) {
            System.out.println("Error loading vouchers: " + e.getMessage());
        }
        return vouchers;
    }
}
