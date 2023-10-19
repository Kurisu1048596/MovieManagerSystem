package MovieManage;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class User {

    public String username;
    public String password;
    protected String telephone;
    public String id;
    protected String data;
    protected String email;
    public static MovieManagementSystem system = new MovieManagementSystem();

    Scanner scanner = new Scanner(System.in);
    public User(String username, String password,String telephone,String id,String data,String email) {
        this.email = email;
        this.data = String.valueOf(data);
        this.telephone =telephone;
        this.id = id;
        this.username = username;
        this.password = password;
    }
}
