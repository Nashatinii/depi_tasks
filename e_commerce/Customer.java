package e_commerce;
import java.util.Scanner;
public class Customer extends User {
    private String address ;
private String order_name;


    //constractor
    public Customer(String username, String email, int user_id, String address , String password) {
        super(username, email, user_id,password);
        this.address=address;
    }

    //methods
    public void place_order(){
        Scanner input = new Scanner(System.in);
        System.out.println("enter order name");
        String order= input.nextLine();
        this.order_name=order;
        System.out.println("order placed for " + order_name);
    }
    public void place_order(product p){
      this.order_name= p.getProduct_name();
        System.out.println("order placed for " + order_name);
    }
    public void place_order(product p,int q){
      this.order_name=p.getProduct_name();
        System.out.println("order placed for " + order_name + " with quantity "+q);
    }

    @Override
    public String get_user_details() {
       return super.get_user_details()+" ordername: " +order_name +" address: "+address;
    }
}
