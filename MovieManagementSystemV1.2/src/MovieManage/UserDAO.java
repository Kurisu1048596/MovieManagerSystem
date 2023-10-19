package MovieManage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import static MovieManage.User.userDAO;

public class UserDAO {
    private String filePath;

    public UserDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<User> loadUsersFromFile() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) { // 假设每行有7个字段
                    String userType = parts[0].trim();
                    String username = parts[1].trim();
                    String password = parts[2].trim();
                    String telephone = parts[3].trim();
                    String id = parts[4].trim();
                    String data = parts[5].trim();
                    String email = parts[6].trim();

                    User user = createUser(userType, username, password, telephone, id, data, email);
                    if (user != null) {
                        users.add(user);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    private User createUser(String userType, String username, String password, String telephone, String id, String data, String email) {
        switch (userType) {
            case "Admin":
                return new Admin(username, password, telephone, id, data, email,userType);
            case "Manager":
                return new Manager(username, password, telephone, id, data, email,userType);
            case "FrontDesk":
                return new FrontDesk(username, password, telephone, id, data, email,userType);
            case "Consumer":
                return new Consumer(username, password, telephone, id, data, email, "bronze",userType);
            // 如果有其他用户类型，可以在这里添加
            default:
                return null; // 未知类型的用户
        }
    }

    public boolean updateUser(String usernameToFind, String newPassword) {
        List<User> users = loadUsersFromFile();
        boolean updated = false;
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getUsername().equals(usernameToFind)) {
                // 找到匹配的用户
                user.setPassword(newPassword);
                updated = true;
                break;
            }
        }
        // 更新完用户信息后，将用户列表写回文件
        writeUsersToFile(users);
        return updated;
    }
    public void writeUsersToFile(List<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (User user : users) {
                // 将每个用户的信息写入文件
                writer.write(user.toCsv()); // toCsv() 方法将用户对象转换为逗号分隔的字符串
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void refresh(){
    }//刷新文本状态
}