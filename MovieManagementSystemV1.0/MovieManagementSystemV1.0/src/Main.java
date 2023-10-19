import MovieManage.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main extends User
{
    public Main(String username, String password, String telephone, String id, String data, String email) {
        super(username, password, telephone, id, data, email);
    }

    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        system.initmovie();
        users.add(new Admin("admin", "admin123","18000000000","a00001","Fri Aug 25 14:21:02 CST 2023","180000000000@qq.com"));
        users.add(new Manager("manager", "manager123","18099999999","m00001","Fri Aug 25 14:21:02 CST 2023","18099999999@qq.com"));
        users.add(new FrontDesk("frontdesk", "frontdesk123","18088888888","f00001","Fri Aug 25 14:21:02 CST 2023","18088888888@qq.com"));
        users.add(new Consumer("user", "user123","18077777777","c00001","Fri Aug 25 14:21:02 CST 2023","180077777777@qq.com","bronze"));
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
                        for (User user : users) {
                            if (user.username.equals(username) && user.password.equals(password)) {
                                currentUser = user;
                                break;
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
                                            currentUser.password = ((Admin) currentUser).passwordcontrol(password);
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
                            // 实现前台操作的逻辑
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
                    Consumer currentUser=new Consumer("null","null","null","null","null","null","null");
                    currentUser.register(users);
                    break;
                }
            }

        }
    }
}