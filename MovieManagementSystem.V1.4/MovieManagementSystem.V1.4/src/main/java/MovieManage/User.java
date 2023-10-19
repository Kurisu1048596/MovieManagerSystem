package MovieManage;
import java.util.List;
import java.util.Scanner;
import java.io.Serializable;

public class User implements Serializable {
    static UserExcelDAO userDAO = new UserExcelDAO("user.xlsx");
    public static List<User> users = userDAO.loadUsersFromFile();
    public String username;
    public String password;
    public String userType;
    protected String telephone;
    public String id;
    protected String data;
    protected String email;
    public static MovieManagementSystem system = new MovieManagementSystem();

    Scanner scanner = new Scanner(System.in);
    public User(String username, String password,String telephone,String id,String data,String email,String userType) {
        this.email = email;
        this.userType = userType;
        this.data = String.valueOf(data);
        this.telephone =telephone;
        this.id = id;
        this.username = username;
        this.password = password;
    }
    public String toCsv() {
        // 将用户对象的属性按逗号分隔组成一个字符串
        return userType + "," + username + "," + password + "," + telephone + "," + id + "," + data + "," + email;
    }
    public String getUserType() {
        return userType;
    }
    public String getTelephone() {
        return telephone;
    }
    public String getData() {
        return data;
    }
    public String getEmail() {
        return email;
    }
    public String getUsername() {
        return username;
    }
    public String getId() {
        return id;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public void updateUser(String newPassword) {
        // 在这里更新用户信息，可以使用 setter 方法
        setPassword(newPassword);
    }
}
