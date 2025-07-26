package e_commerce;

public class product {

    private String product_id;
    private String product_name;
    private double price;
    private int stockquantity ;

    //constractor

    public product( String product_id, String product_name, double price ,int stock_quantity ){
        this.product_id=product_id;
        this.product_name=product_name;
        this.price=price>=0 ?price : 0;
        this.stockquantity=stock_quantity>=0 ? stock_quantity:0;

    }
    //getter

    public String getProduct_id() {
        return product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockquantity() {
        return stockquantity;
    }


    //setter

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setStockquantity(int stockquantity) {
        if(stockquantity>=0) {
            this.stockquantity = stockquantity;
            System.out.println("new quantity set to "+product_name+ " with " +stockquantity);

        } else
            throw new IllegalArgumentException("quantity wrong no negative at least 0");

    }

    public void setPrice(double price) {
        if(price>=0) {
            this.price = price;
            System.out.println("new price set to "+ product_name +" with "+price);

        } else
            throw new IllegalArgumentException("price wrong must be positive");
    }

}
