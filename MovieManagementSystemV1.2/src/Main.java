import MovieManage.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main extends User
{
    public Main(String username, String password,String telephone,String id,String data,String email,String userType) {
        super(username, password, telephone, id, data, email,userType);

    }

    public static void main(String[] args) {
        UserDAO userDAO= new UserDAO("user.txt");
        List<User> users = userDAO.loadUsersFromFile();
        system.loadSeatInfoFromFile();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1.登录");
            System.out.println("2.注册");
            int choice=scanner.nextInt();
            switch (choice){
                case 1:{
                    String trash = scanner.nextLine();
                    boolean running =true;
                    while (running) {
                        System.out.println("请输入用户名：");
                        String username = scanner.nextLine();
                        System.out.println("请输入密码：");
                        String password = scanner.nextLine();

                        User currentUser = null;
                        boolean a=true;
                        if(a) {
                            //PasswordHashingUtil.verifyPassword(password,user.password)
                            //user.password.equals(password)
                            for (User user : users) {
                                if (user.username.equals(username) && PasswordHashingUtil.verifyPassword(password,user.password)) {
                                    currentUser = user;
                                    break;
                                }
                            }
                        }

                        if (currentUser instanceof Admin) {
                            {
                                boolean run=true;
                                while(run)
                                {
                                    System.out.println("欢迎进入管理员系统");
                                    System.out.println("1.用户管理");
                                    System.out.println("2.修改你的密码");
                                    System.out.println("3.重置用户密码");
                                    System.out.println("4.退出");
                                    int choiceee =scanner.nextInt();
                                    switch (choiceee){
                                        case 1:
                                            ((Admin) currentUser).infomanage(users, running);
                                            break;
                                        case 2:
                                            currentUser.password = PasswordHashingUtil.hashPassword(((Admin) currentUser).passwordcontrol(password));
                                            currentUser.updateUser(currentUser.password);
                                            userDAO.writeUsersToFile(users);
                                            users = userDAO.loadUsersFromFile();
                                            break;
                                        case 3 :
                                            ((Admin) currentUser).resetpassword(users);
                                            break;
                                        case 4:
                                            run=false;
                                            trash=scanner.nextLine();
                                            break;
                                        default:
                                            System.out.println("Invalid choice. Please try again.");
                                    }
                                }
                            }
                        }
                        else if (currentUser instanceof Manager) {
                            ((Manager) currentUser).ManagerControl(running,users,password,currentUser.id);
                        }
                        else if (currentUser instanceof FrontDesk) {
                            ((FrontDesk) currentUser).FrontDeskControl(running);
                        }
                        else if (currentUser instanceof Consumer) {
                            ((Consumer) currentUser).ConsumerDeskControl(currentUser);
                        } else {
                            System.out.println("用户名或密码错误，请重新输入");
                        }
                    }
                    break;
                }
                case 2:{
                    Consumer currentUser=new Consumer("null","null","null","null","null","null","bronze","Consumer");
                    currentUser.register(users);
                    break;
                }
            }

        }
    }
}