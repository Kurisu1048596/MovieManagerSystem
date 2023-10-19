package MovieManage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Consumer extends User {
    private int row;
    private int col;
    protected String level;

    public Consumer(String username, String password, String telephone, String id, String data, String email, String level,String userType) {
        super(username, password, telephone, id, data, email,userType);
        this.level = level;
    }

    protected int totalmoney = 0;
    protected int totaltimes = 0;
    Scanner in = new Scanner(System.in);
    boolean running = true;
    User currentUser = null;
    FronDeskManage a = new FronDeskManage(7, 12);
    TicketHistoryManager thm = new TicketHistoryManager();
    TicketManager tm = new TicketManager();

    public void ConsumerDeskControl(User currentUser) {
        running = true;
        while (running) {
            System.out.println("1.密码管理");
            System.out.println("2.购票");
            System.out.println("3.退出");
            int choice = in.nextInt();
            switch (choice) {
                case 1: {
                    running = true;
                    while (running) {
                        System.out.println("1.修改密码");
                        System.out.println("2.重置密码");
                        System.out.println("3.退出");
                        int choice1 = in.nextInt();
                        switch (choice1) {
                            case 1:
                                for(User user:users) {
                                    if(user.telephone.equals(telephone)){
                                    user.password=passwordcontrol();
                                    userDAO.writeUsersToFile(users);
                                    users = userDAO.loadUsersFromFile();}
                                }
                                break;
                            case 2:
                                for(User user:users) {
                                    if(user.telephone.equals(telephone)){
                                        user.password=resetpassword();
                                    userDAO.writeUsersToFile(users);
                                    users = userDAO.loadUsersFromFile();}
                                }
                                break;
                            case 3:
                                running = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                        break;
                    }
                }
                break;
                case 2:
                    buyticket();
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    public String resetpassword() {
        System.out.println("你想重置你的密码为初始密码123456?请输入你的用户名以及注册使用的邮箱");
        String name = scanner.nextLine();
        String eemail = scanner.nextLine();
        if (username.equals(name) || email.equals(eemail)) {
            password=PasswordHashingUtil.hashPassword("123456");
            updateUser(password);
            System.out.println("成功！！！");
            return password;
        }
        return "error";
    }

    public String passwordcontrol() {
        System.out.println("请输入你要修改的密码");
        password = scanner.nextLine();
        updateUser(password);
        return password;
    }

    public void register(List<User> users) {
        System.out.println("请输入注册用户名");
        username = scanner.nextLine();
        System.out.println("请输入注册密码");
        String curpassword = scanner.nextLine();
        password=PasswordHashingUtil.hashPassword(curpassword);
        System.out.println("请输入注册id");
        id = scanner.nextLine();
        System.out.println("请输入注册电话");
        telephone = scanner.nextLine();
        System.out.println("请输入注册邮箱");
        email = scanner.nextLine();
        level = "bronze";
        data = String.valueOf(new Date());
        users.add(new Consumer(username, password, telephone, id, data, email, level,userType));
        userDAO.writeUsersToFile(users);
        users = userDAO.loadUsersFromFile();
        System.out.println("成功！！！");

    }

    public void buyticket() {
        boolean running1 = true;
        while (running1) {
            System.out.println("欢迎进入购票系统");
            System.out.println("1.查看所有电影放映信息");
            System.out.println("2.查看指定电影放映信息");
            System.out.println("3.购票");
            System.out.println("4.付账（模拟的支付渠道：支付宝、微信、银行卡）");
            System.out.println("5.取票");
            System.out.println("6.查看购票历史");
            System.out.println("7.退出");
            int choice;
            choice = in.nextInt();
            this.row = row;
            this.col = col;
            String Seatresult;
            switch (choice) {

                case 1:
                    system.listMovies();
                    break;
                case 2:
                    String moviename = system.searchShowtime();
                    system.printSpecificShowtimeSeatMatrix2(moviename);
                    break;
                case 3:
                    System.out.println("请输入你要买票的电影名称");
                    String trash = in.nextLine();
                    String name = in.nextLine();
                    System.out.println("请输入你要预定座位的行号");
                    this.row = in.nextInt();
                    System.out.println("请输入你要预定座位的列号");
                    this.col = in.nextInt();
                    Movie movie = system.findMovieByTitle(name);
                    MovieShowtime showtime = system.findShowtimeByMovie(movie);
                    a.reserveSeat(row - 1, col - 1, showtime);
                    break;
                case 4:
                    System.out.println("请输入你要支付的电影名称");
                    String trash1 = in.nextLine();
                    String name1 = in.nextLine();
                    boolean Buy_Result = a.makePaymentForSeat(a, system.findShowtimeByMovie(system.findMovieByTitle(name1)));
                    if (Buy_Result) {
                        Seatresult = this.row + "行" + this.col + "列";
                        Date currentTime = new Date();
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String tickettime = sdf.format(currentTime);
                        thm.recordTicketPurchase(username, tm.issueTicket(system.findShowtimeByMovie(system.findMovieByTitle(name1)), Seatresult, tickettime));
                        //tm.issueTicket(system.findShowtimeByMovie(system.findMovieByTitle(name1)),Seatresult,tickettime);
                        totaltimes += 1;
                        totalmoney += system.findShowtimeByMovie(system.findMovieByTitle(name1)).getPrice();
                            movie = system.findMovieByTitle(name1);
                            showtime = system.findShowtimeByMovie(movie);
                            showtime.saveSeatInfoToFile(showtime);
                    }
                    break;
                case 5:
                    System.out.println("请输入你的电子ID编号以取票");

                    trash = in.nextLine();
                    String ID = in.nextLine();
                    String result = tm.retrieveTicketInfo(ID);
                    System.out.println(result);
                    break;
                case 6:
                    thm.viewTicketHistory(username);
                    break;
                case 7:
                    running1 = false;
                    break;
            }
        }
    }

    public void loading(List<User> users) {
        System.out.println("请输入用户名：");
        String username = scanner.nextLine();
        System.out.println("请输入密码：");
        String password = scanner.nextLine();
        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                currentUser = user;
                break;
            }
        }
        if (currentUser instanceof Consumer) {
            System.out.println("登陆成功！！！");
            ConsumerDeskControl(currentUser);
        } else {
            System.out.println("登录失败");
        }

    }
}
