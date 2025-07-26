package e_commerce;

public class User {
    private int user_id;
    private String username;
    private String email;
private String password;
    //constructor

    public User(String username,String email,int user_id,String password){
        this.user_id=user_id;
        this.email=email;
        this.username=username;
        this.password=password;
    }

    //getter

    public String getPassword() {
        return password;
    }

    //methods
    public String get_user_details(){
      return  "user_id: " +user_id+ " user_name: "+ username+ " email: " +email;
    }

}
