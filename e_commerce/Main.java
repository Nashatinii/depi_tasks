package e_commerce;
public class Main {
    public static void main(String[] args) {

User u_obj=new User("mohamed","@gmail0.com",1234,"messi");
Admin a_obj=new Admin("mohamed","@gmail0.com",1234,"cr7","admin");
Customer c_obj=new Customer("mohamed","@gmail0.com",1234,"Ainshams","salah");
Customer c2_obj=new Customer("nashat","@gmail0.com",123456,"qaluop","haland");

product p1 = new product("p01", "Laptop", 5000, 10);

//overriding
        System.out.println(u_obj.get_user_details());
        System.out.println(a_obj.get_user_details());
        System.out.println(c_obj.get_user_details());
        System.out.println(c2_obj.get_user_details());

//overloading
        c_obj.place_order();
        System.out.println(c_obj.get_user_details());
        System.out.println(c2_obj.get_user_details());

        c_obj.place_order(p1);
        System.out.println(c2_obj.get_user_details());
        c_obj.place_order(p1,5);

        //interface
credit_payment obj1=new credit_payment();
paypal_payment obj2=new paypal_payment();
obj1.process_payment();
obj1.validate_card();
obj2.process_payment();
obj2.validate_card();


    }

}