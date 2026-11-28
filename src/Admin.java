import java.util.ArrayList;

public class Admin extends User {
    public Admin(String username, String password, String fullName) {
        super(username, password, fullName, "Admin");
    }

    public double getTotalEarnings(ArrayList<Order> orders) {
        double total = 0;
        for (Order o : orders) {
            total += o.getTotal();
        }
        return total;
    }

    public FoodItem getMostOrdered(ArrayList<FoodItem> menu) {
        FoodItem most = null;
        int highest = 0;
        for (FoodItem item : menu) {
            if (item.getOrderCount() > highest) {
                highest = item.getOrderCount();
                most = item;
            }
        }
        return most;
    }

    public FoodItem getLeastOrdered(ArrayList<FoodItem> menu) {
        FoodItem least = null;
        int lowest = Integer.MAX_VALUE;
        for (FoodItem item : menu) {
            if (item.getOrderCount() < lowest) {
                lowest = item.getOrderCount();
                least = item;
            }
        }
        return least;
    }

    public void viewOrderCounts(ArrayList<FoodItem> menu) {
        System.out.println("\n=== Order Count per Item ===");
        for (FoodItem item : menu) {
            System.out.println(item.getName() + " : " + item.getOrderCount() + " orders");
        }
    }
}
