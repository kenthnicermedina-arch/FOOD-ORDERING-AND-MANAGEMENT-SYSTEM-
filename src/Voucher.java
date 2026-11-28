public class Voucher {
    private String code;
    private double discountPercent;
    private boolean isActive;

    public Voucher(String code, double discountPercent) {
        this.code = code.toUpperCase();
        this.discountPercent = discountPercent;
        this.isActive = true;
    }

    public String getCode() { return code; }
    public double getDiscountPercent() { return discountPercent; }
    public boolean isActive() { return isActive; }

    public boolean isValid(String inputCode) {
        return isActive && inputCode.equalsIgnoreCase(code);
    }

    public double getDiscountAmount(double total) {
        return total * (discountPercent / 100);
    }

    public void deactivate() { isActive = false; }
}
