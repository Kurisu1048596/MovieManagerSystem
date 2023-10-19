package MovieManage;

import java.util.Date;
import java.util.List;

public class Admin extends User{
    public Admin(String username, String password, String telephone, String id, String data, String email,String userType) {
        super(username, password, telephone, id, data, email,userType);
    }

    public String passwordcontrol(String password) {
        System.out.println("请输入你要修改的密码");
        //       String trash=scanner.nextLine();
        password = scanner.nextLine();
        return password;

    }

    public void resetpassword(List<User> users) {
        int count = 0;
        System.out.println("你想重置谁的密码为初始密码123456?请输入他的id");
        String num = scanner.nextLine();
        for (User user : users) {
            if (user.id.equals(num)){
                user.password = PasswordHashingUtil.hashPassword("123456");
                user.updateUser(user.password);
                userDAO.writeUsersToFile(users);
                users = userDAO.loadUsersFromFile();}
        }
    }

    public void infomanage(List<User> users, boolean running) {
        while (running) {
            String trash;
            System.out.println("欢迎进入用户管理系统请输入操作命令：");
            System.out.println("1.列出影城方用户（经理、前台）信息");
            System.out.println("2.删除影城方用户信息");
            System.out.println("3.查询影城方用户信息");
            System.out.println("4.增加影城方用户（经理、前台）信息");
            System.out.println("5.修改影城方用户（经理、前台）信息：");
            System.out.println("6.退出");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: {
                    int count = -1;

                    for (User user : users) {
                        count++;
                        if (user instanceof Manager || user instanceof FrontDesk) {
                            System.out.println("用户" + count);
                            System.out.println("用户ID:      " + user.id);
                            System.out.println("用户名：      " + user.username);
                            System.out.println("用户注册日期： " + user.data);
                            System.out.println("用户电话:     " + user.telephone);
                            System.out.println("用户邮箱:     " + user.email);
                        }
                    }
                    break;
                }
                case 2: {
                    trash = scanner.nextLine();
                    System.out.println("请输入你要删除的用户序号");
                    int num = scanner.nextInt();
                    System.out.println("你确定要删除用户" + num + "吗？");
                    System.out.println("输入 1 确定");
                    int num1 = scanner.nextInt();
                    if (num1 == 1) {
                        users.remove(num);
                        userDAO.writeUsersToFile(users);
                        users = userDAO.loadUsersFromFile();
                        System.out.println("成功删除！");
                    } else
                        break;
                }
                break;
                case 3: {
                    trash = scanner.nextLine();
                    System.out.println("请输入你要查找的用户ID或者用户名");
                    String message = scanner.nextLine();
                    for (User user : users) {
                        if ((user.id.equals(message)) || (user.username.equals(message))) {
                            System.out.println("用户ID:      " + user.id);
                            System.out.println("用户名：      " + user.username);
                            System.out.println("用户注册日期： " + user.data);
                            System.out.println("用户电话:     " + user.telephone);
                            System.out.println("用户邮箱:     " + user.email);
                        }
                    }
                    break;
                }
                case 4: {
                    trash = scanner.nextLine();
                    System.out.println("请输入新增用户的用户名");
                    String Username = scanner.nextLine();
                    System.out.println("请输入新增用户的密码");
                    String Password = PasswordHashingUtil.hashPassword(scanner.nextLine());
                    System.out.println("请输入新增用户的id");
                    String Id = scanner.nextLine();
                    System.out.println("请输入新增用户的电话");
                    String Telephone = scanner.nextLine();
                    System.out.println("请输入新增用户的邮箱");
                    String Email = scanner.nextLine();
                    String Data = String.valueOf(new Date());
                    System.out.println("请输入新增用户的类型");
                    System.out.println("1.经理   2.前台   ");
                    int num = scanner.nextInt();
                    boolean flag = Uniquenesscheck(users, Id, Username, Telephone, Email);
                    while (flag) {
                        if (num == 1) {
                            String usertype="Manager";
                            users.add(new Manager(Username, Password, Telephone, Id, Data, Email,usertype));
                            System.out.println("成功！！！");
                            userDAO.writeUsersToFile(users);
                            users = userDAO.loadUsersFromFile();
                            break;
                        } else if (num == 2) {
                            String usertype="Frontdesk";
                            users.add(new FrontDesk(Username, Password, Telephone, Id, Data, Email,usertype));
                            System.out.println("成功！！！");
                            userDAO.writeUsersToFile(users);
                            users = userDAO.loadUsersFromFile();
                            break;
                        } else {
                            System.out.println("Invalid choice. Please try again.");
                            break;
                        }
                    }
                    break;
                }
                case 5: {
                    trash = scanner.nextLine();
                    System.out.println("请输入你要修改用户的ID");
                    String message = scanner.nextLine();
                    int count = 0;
                    for (User userr : users) {
                        if (userr.id.equals(message)) {
                            System.out.println("请输入用户将要修改的用户名");
                            userr.username = scanner.nextLine();
                            System.out.println("请输入用户将要修改的电话");
                            userr.telephone = scanner.nextLine();
                            System.out.println("请输入用户将要修改的邮箱");
                            userr.email = scanner.nextLine();
                            userr.data = String.valueOf(new Date());
                            System.out.println("请输入修改用户的类型");
                            System.out.println("1.经理   2.前台   ");
                            int num = scanner.nextInt();
                            while (true) {
                                if (num == 1) {
                                    userr.userType="Manager";
                                    users.set(count, new Manager(userr.username, userr.password, userr.telephone, userr.id, userr.data, userr.email,userr.userType));
                                    System.out.println("成功！！！");
                                    userDAO.writeUsersToFile(users);
                                    users = userDAO.loadUsersFromFile();
                                    break;
                                } else if (num == 2) {
                                    userr.userType="Frontdesk";
                                    users.set(count, new FrontDesk(userr.username, userr.password, userr.telephone, userr.id, userr.data, userr.email,userr.userType));
                                    System.out.println("成功！！！");
                                    userDAO.writeUsersToFile(users);
                                    users = userDAO.loadUsersFromFile();
                                    break;
                                } else {
                                    System.out.println("Invalid choice. Please try again.");
                                    continue;
                                }
                            }
                            count++;
                        }

                    }
                    break;
                }
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public boolean Uniquenesscheck(List<User> users, String id, String username, String telephone, String email) {
        for (User user : users) {
            if (user.username.equals(username) || user.id.equals(id) || user.telephone.equals(telephone) || user.email.equals(email)) {
                System.out.println("请检查你的id 用户名 电话 邮箱是否唯一");
                return false;
            }
        }
        return true;
    }
}
