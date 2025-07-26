import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        product obj1=new product("123","laptop",25,5,"gaming");
        product obj2=new product("123","mouse",100,0,"gaming");
//obj1.is_in_stock();
//obj2.is_in_stock();
//        System.out.println(obj1);
//        obj1.add_stock(5);
//        obj1.add_stock(-1);
//        System.out.println(obj1);
//        obj1.setPrice(5555555);
//        obj1.setPrice(0);
//        System.out.println(obj1);
//
//        System.out.println(obj1);
//        System.out.println(obj2);
//        obj2.add_stock(7);
//        obj2.reduce_stock(2);
//        obj2.reduce_stock(6);

        List<product> products_list = new ArrayList<>();
        products_list.add(new electronic_product("e01", "Laptop", 5000, 3, "Electronics", 30));
        products_list.add(new book_product("b01", "Java Book", 150, 10, "Books", "mohamed salah"));

        for(product p : products_list){
            System.out.println(p);
        }
    }
}