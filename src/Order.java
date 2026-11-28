import java.util.ArrayList;

public class Order {
    private String orderID;
    private String customerName;
    private ArrayList<FoodItem> items;
    private ArrayList<Integer> quantities;
    private double subtotal;
    private double discount;
    private double total;
    private String voucherUsed;

    public Order(String orderID, String customerName) {
        this.orderID = orderID;
        this.customerName = customerName;
        items = new ArrayList<>();
        quantities = new ArrayList<>();
        subtotal = 0;
        discount = 0;
        total = 0;
        voucherUsed = "None";
    }

    public void addItem(FoodItem item, int qty) {
        items.add(item);
        quantities.add(qty);
        item.incrementOrderCount();
        calculateSubtotal();
    }

    public void calculateSubtotal() {
        subtotal = 0;
        for (int i = 0; i < items.size(); i++) {
            subtotal += items.get(i).getPrice() * quantities.get(i);
        }
        total = subtotal - discount;
    }

    public boolean applyVoucher(Voucher voucher) {
        if (voucher != null && voucher.isActive()) {
            discount = voucher.getDiscountAmount(subtotal);
            voucherUsed = voucher.getCode();
            total = subtotal - discount;
            return true;
        }
        return false;
    }

    public double getSubtotal() { return subtotal; }
    public double getDiscount() { return discount; }
    public double getTotal() { return total; }
    public String getOrderID() { return orderID; }
    public String getCustomerName() { return customerName; }
    public String getVoucherUsed() { return voucherUsed; }
    public ArrayList<FoodItem> getItems() { return items; }
    public ArrayList<Integer> getQuantities() { return quantities; }

    public String toFileString() {
        StringBuilder itemStr = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            itemStr.append(items.get(i).getItemID()).append(":")
                   .append(quantities.get(i)).append(",");
        }
        if (itemStr.length() > 0) {
            itemStr.setLength(itemStr.length() - 1);
        }
        return orderID + "|" + customerName + "|" + itemStr + "|" 
             + subtotal + "|" + discount + "|" + total + "|" + voucherUsed;
    }

    public static Order fromFileString(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length >= 7) {
                Order order = new Order(parts[0], parts[1]);
                order.subtotal = Double.parseDouble(parts[3]);
                order.discount = Double.parseDouble(parts[4]);
                order.total = Double.parseDouble(parts[5]);
                order.voucherUsed = parts[6];
                return order;
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
}
