public class book_product extends product{
private String authore;
    public book_product(String product_id, String product_name, double price, int stock_quantity, String category, String authore) {
        super(product_id, product_name, price, stock_quantity, category);
        this.authore=authore;
    }

    public String getAuthore() {
        return authore;
    }

    @Override
    public String toString() {
        return super.toString()+ "authore"+authore;
    }
}
