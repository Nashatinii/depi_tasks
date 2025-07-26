package e_commerce;

public class Admin extends User {
    private String role;

    //constractor
    public Admin(String username, String email, int user_id,String password,String role) {
        super(username, email, user_id,password);
        this.role=role;
    }
    //methods
    public void update_product(){
        System.out.println("product updated");
    }

    @Override
    public String get_user_details() {
        return super.get_user_details()+" my password: "+getPassword()+" role: "+role;
    }
}
