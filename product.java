public class product
{
    private String product_id;
    private String product_name;
private double price;
private int stockquantity ;
private String category;

//constructor


public product(  String product_id, String product_name, double price, int stock_quantity , String category)
{
    this.product_id=product_id;
this.product_name=product_name;
this.price=price>=0 ?price : 0;
this.category=category;
this.stockquantity=stock_quantity>=0 ? stock_quantity:0;

}

//getters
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

    public String getCategory() {
        return category;
    }

//seters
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

    //methods
    public  boolean is_in_stock (){
if (stockquantity>0){
    System.out.println(product_name + " (trueee) is in stock with quantity "+ stockquantity);
    return true;
}else{
    System.out.println(product_name + " (falsee) is not in stock ");
    return false;
    }

}

public boolean reduce_stock(int quantity){
    if(quantity<=stockquantity){
        stockquantity-=quantity;
        System.out.println("(tuee) reduce " + quantity + " from " +product_name +" current quantity is "+ stockquantity);
        return true;
    }else
        System.out.println(" (falsee) cant reduce becuase quantity is "+ stockquantity +" only");

        return false;
}

public void add_stock(int quantity){
if (quantity>0){
    stockquantity+=quantity;
    System.out.println("added "+ quantity +" to stock quantity " + " current quantity is " +stockquantity);

}else {
    System.out.println("invalid quantity");
}

}

    @Override
    public String toString() {
return
        "product_id " + product_id +
        " product_name " + product_name+
                " product_price " + price+
        " product_category " + category +
        " product_quantity " + stockquantity;

    }
}