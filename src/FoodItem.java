public class FoodItem {
    private String itemID;
    private String name;
    private double price;
    private int orderCount;

    public FoodItem(String itemID, String name, double price) {
        this.itemID = itemID;
        this.name = name;
        this.price = price;
        this.orderCount = 0;
    }

    public String getItemID() { return itemID; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getOrderCount() { return orderCount; }
    public void setOrderCount(int count) { orderCount = count; }
    public void incrementOrderCount() { orderCount++; }

    public String getDetails() {
        return itemID + " - " + name + " : ₱" + String.format("%.2f", price);
    }
}
