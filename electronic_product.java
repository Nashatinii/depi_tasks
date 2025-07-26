public class electronic_product extends product{

    private int warentelly_months;
    public electronic_product(String product_id, String product_name, double price, int stock_quantity, String category , int warentelly_months) {
        super(product_id, product_name, price, stock_quantity, category);
        this.warentelly_months=warentelly_months;
    }

    public int getWarentelly_months() {
        return warentelly_months;
    }

    public void setWarentelly_months(int warentelly_months) {
        if (warentelly_months > 0) {
            this.warentelly_months = warentelly_months;
            System.out.println("new warentelly_months set with " + warentelly_months);
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                " warentelly_months " + warentelly_months;

    }
}
