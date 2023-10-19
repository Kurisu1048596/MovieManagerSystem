package MovieManage;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserExcelDAO {
    private String filePath;

    public UserExcelDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<User> loadUsersFromFile() {
        List<User> users = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 假设用户数据在第一个工作表中

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue; // 跳过标题行
                }

                String userType = row.getCell(0).getStringCellValue();
                String username = row.getCell(1).getStringCellValue();
                String password = row.getCell(2).getStringCellValue();
                String telephone = row.getCell(3).getStringCellValue();
                String id = row.getCell(4).getStringCellValue();
                String data = row.getCell(5).getStringCellValue();
                String email = row.getCell(6).getStringCellValue();

                User user = createUser(userType, username, password, telephone, id, data, email);
                if (user != null) {
                    users.add(user);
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
                return new Admin(username, password, telephone, id, data, email, userType);
            case "Manager":
                return new Manager(username, password, telephone, id, data, email, userType);
            case "FrontDesk":
                return new FrontDesk(username, password, telephone, id, data, email, userType);
            case "Consumer":
                return new Consumer(username, password, telephone, id, data, email, "bronze", userType);
            // 如果有其他用户类型，可以在这里添加
            default:
                return null; // 未知类型的用户
        }
    }

    public boolean updateUser(String usernameToFind, String newPassword) {
        List<User> users = loadUsersFromFile();
        boolean updated = false;
        for (User user : users) {
            if (user.getUsername().equals(usernameToFind)) {
                // 找到匹配的用户
                user.setPassword(newPassword);
                updated = true;
                break;
            }
        }
        // 更新完用户信息后，将用户列表写回Excel文件
        writeUsersToFile(users);
        return updated;
    }

    public void writeUsersToFile(List<User> users) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet(); // 创建新的工作表

            // 创建标题行
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("UserType");
            headerRow.createCell(1).setCellValue("Username");
            headerRow.createCell(2).setCellValue("Password");
            headerRow.createCell(3).setCellValue("Telephone");
            headerRow.createCell(4).setCellValue("ID");
            headerRow.createCell(5).setCellValue("Data");
            headerRow.createCell(6).setCellValue("Email");

            // 写入用户数据
            int rowNum = 1;
            for (User user : users) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(user.getUserType());
                row.createCell(1).setCellValue(user.getUsername());
                row.createCell(2).setCellValue(user.getPassword());
                row.createCell(3).setCellValue(user.getTelephone());
                row.createCell(4).setCellValue(user.getId());
                row.createCell(5).setCellValue(user.getData());
                row.createCell(6).setCellValue(user.getEmail());
            }

            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void refresh() {
        // 刷新Excel状态
    }
}
