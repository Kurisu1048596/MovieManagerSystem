package MovieManage;

import java.util.List;

public class Manager extends User {
    public Manager(String username, String password,String telephone,String id,String data,String email,String userType) {
        super(username, password, telephone, id, data, email,userType);
    }

    public void ManagerControl(boolean running, List<User> users, String password, String id) {
        while (running) {
            System.out.println("请输入操作命令：");
            System.out.println("1.影片管理");
            System.out.println("2.排片管理");
            System.out.println("3.用户管理");
            System.out.println("4.密码管理");
            System.out.println("5.退出");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    system.runMovie();
                    break;
                case 2:
                    system.runMovieShowtime();
                    break;
                case 3: {
                    int count = -1;

                    for (User user : users) {
                        count++;
                        if (user instanceof Consumer) {
                            System.out.println("用户" + count);
                            System.out.println("用户ID:      " + user.id);
                            System.out.println("用户名：      " + user.username);
                            System.out.println("用户级别：      " + ((Consumer) user).level);
                            System.out.println("用户注册日期： " + user.data);
                            System.out.println("用户累计消费总金额： " + ((Consumer) user).totalmoney);
                            System.out.println("用户累计消费次数： " + ((Consumer) user).totaltimes);
                            System.out.println("用户电话:     " + user.telephone);
                            System.out.println("用户邮箱:     " + user.email);
                        }
                    }
                    break;
                }
                case 4: {
                    String trash = scanner.nextLine();
                    boolean flag = true;
                    while (flag) {
                        System.out.println("1.修改自身密码");
                        System.out.println("2.重置用户(消费者)密码");
                        System.out.println("3.退出");
                        int num = scanner.nextInt();
                        switch (num) {
                            case 1: {
                                for (User user : users) {
                                    if (user.id == id) {
                                        trash = scanner.nextLine();
                                        System.out.println("请输入新密码");
                                        user.password =PasswordHashingUtil.hashPassword(scanner.nextLine());
                                        user.updateUser(user.password);
                                        userDAO.writeUsersToFile(users);
                                        users = userDAO.loadUsersFromFile();
                                        System.out.println("修改成功");
                                    }
                                }
                            }
                            break;
                            case 2: {
                                trash = scanner.nextLine();
                                int count = 0;
                                System.out.println("你想重置谁的密码为初始密码123456?请输入他的id");
                                for (User user : users) {
                                    if (user instanceof Consumer) {
                                        System.out.println("用户" + count);
                                        System.out.println("用户ID:      " + user.id);
                                        System.out.println("用户名：      " + user.username);
                                    }
                                    count++;
                                }
                                String num1 = scanner.nextLine();
                                for (User user : users) {
                                    if (user.id.equals(num1)) {
                                        user.password =PasswordHashingUtil.hashPassword("123456");
                                        user.updateUser(user.password);
                                        userDAO.writeUsersToFile(users);
                                        users = userDAO.loadUsersFromFile();
                                        System.out.println("用户" + count + "的密码已重置");
                                        break;
                                    }
                                }
                            }
                            break;
                            case 3:
                                flag = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    }
                }

                break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
