package MovieManage;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
public class MovieManagementSystem {
    Scanner in=new Scanner(System.in);
    public static List<Movie> movies = new ArrayList<>();
    public void initmovie(){
        MovieManagementSystem.movies.add(new Movie("小丑", "托德·菲利普斯","华金·菲尼克斯 ","湿冷无望的哥谭市，卑微的亚瑟·弗兰克（华金·菲尼克斯 Joaquin Phoenix 饰）依靠扮演小丑赚取营生。与之相依为命的母亲患有精神疾病，而亚瑟深记母亲的教诲，无论遭受怎样的挫折都笑对人生，却因此让自己背负着莫大的压力，濒临崩溃。他梦想成为一名脱口秀演员，怎奈生活\n一次次将失望狠狠地砸在他的头上。不仅如此，他因意外丢掉了工作，偶然瞥见母亲的秘密，又使他心中燃起对那个与之地位悬殊却从未谋面的父亲的殷切渴望。命运习惯了事与愿违，空荡荡的地铁内，悲伤的小丑在无法自已的癫狂笑声中大开杀戒……", 121));
        MovieManagementSystem.showtimes.add(new MovieShowtime(findMovieByTitle("小丑"), "1", parseDate("2023-10-1 10:00"), 30));
        MovieManagementSystem.movies.add(new Movie("星际穿越", "克里斯托弗·诺兰","马修·麦康纳  "," 近未来的地球黄沙遍野，小麦、秋葵等基础农作物相继因枯萎病灭绝，人类不再像从前那样仰望星空，放纵想象力和灵感的迸发，而是每日在沙尘暴的肆虐下倒数着所剩不多的光景。在家务农的前NASA宇航员库珀（马修·麦康纳 Matthew McConaughey 饰）接连在女儿墨菲（麦肯吉·弗\n依 Mackenzie Foy 饰）的书房发现奇怪的重力场现象，随即得知在某个未知区域内前NASA成员仍秘密进行一个拯救人类的计划。多年以前土星附近出现神秘虫洞，NASA借机将数名宇航员派遣到遥远的星系寻找适合居住的星球。", 169));
        MovieManagementSystem.showtimes.add(new MovieShowtime(findMovieByTitle("星际穿越"), "1", parseDate("2023-10-2 10:00"), 30));
    }
    private Scanner scanner = new Scanner(System.in);
    public void runMovie() {
        boolean running = true;

        while (running) {
            System.out.println("===== Movie Management System =====");
            System.out.println("1. List Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Update Movie");
            System.out.println("4. Delete Movie");
            System.out.println("5. Search Movies");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    listMovies();
                    break;
                case 2:
                    addMovie();
                    break;
                case 3:
                    updateMovie();
                    break;
                case 4:
                    deleteMovie();
                    break;
                case 5:
                    searchMovies();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void listMovies() {
        System.out.println("===== List of Movies =====");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    private void addMovie() {
        System.out.println("===== Add Movie =====");
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Director: ");
        String director = scanner.nextLine();
        System.out.print("Enter Main Actor: ");
        String mainActor = scanner.nextLine();
        System.out.print("Enter Plot Summary: ");
        String plotSummary = scanner.nextLine();
        System.out.print("Enter Duration (minutes): ");
        int duration = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Movie movie = new Movie(title, director, mainActor, plotSummary, duration);
        movies.add(movie);
        System.out.println("Movie added successfully!");
    }

    private void updateMovie() {
        System.out.println("===== Update Movie =====");
        System.out.print("Enter Title of the movie to update: ");
        String title = scanner.nextLine();

        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                System.out.print("Enter new Director: ");
                String newDirector = scanner.nextLine();
                movie.setDirector(newDirector);
                System.out.print("Enter new Main Actor: ");
                String newMainActor = scanner.nextLine();
                movie.setMainActor(newMainActor);
                System.out.print("Enter new Plot Summary: ");
                String newPlotSummary = scanner.nextLine();
                movie.setPlotSummary(newPlotSummary);
                System.out.print("Enter new Duration (minutes): ");
                int newDuration = scanner.nextInt();
                movie.setDuration(newDuration);
                scanner.nextLine(); // Consume newline
                System.out.println("Movie information updated!");
                return;
            }
        }

        System.out.println("Movie not found.");
    }

    private void deleteMovie() {
        System.out.println("===== Delete Movie =====");
        System.out.print("Enter Title of the movie to delete: ");
        String title = scanner.nextLine();

        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                movies.remove(movie);
                System.out.println("Movie deleted!");
                return;
            }
        }

        System.out.println("Movie not found.");
    }

    private void searchMovies() {
        System.out.println("===== Search Movies =====");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        System.out.println("===== Search Results =====");
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getDirector().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getMainActor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(movie);
            }
        }
    }
    //以上为影片增删查改，以下为排片
    public static List<MovieShowtime> showtimes = new ArrayList<>();
    public Movie findMovieByTitle(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equals(title)) {
                return movie;
            }
        }
        return null;
    }
    private void addShowtime() {

        System.out.println("===== Add Showtime =====");
        System.out.print("Enter Movie Title: ");
        String movieTitle = scanner.nextLine();
        Movie movie = findMovieByTitle(movieTitle);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        System.out.print("Enter Hall: ");
        String hall = scanner.nextLine();
        int showtimesForHall= Integer.parseInt(hall);
        int maxShowtimesPerHall = 5; // Change this according to your requirement
        if (showtimesForHall >= maxShowtimesPerHall) {
            System.out.println("The maximum number of showtimes for this hall has been reached.");
            return;
        }
        System.out.print("Enter Start Time (yyyy-MM-dd HH:mm): ");
        String startTimeStr = scanner.nextLine();
        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        Date startTime = parseDate(startTimeStr);


        // Check if the new showtime overlaps with existing showtimes in the same hall
        if (isShowtimeOverlapping(hall, startTime, movie.getDuration())) {
            System.out.println("The selected time slot overlaps with an existing showtime in the same hall.");
            return;
        }
        // Parse start time

        MovieShowtime showtime = new MovieShowtime(movie, hall, startTime, price);
        showtimes.add(showtime);
        System.out.println("Showtime added successfully!");
    }

    private void updateShowtime() {
        boolean running =true;
        System.out.println("===== Update Showtime =====");
        while(running){
            System.out.println("1.单一更改");
            System.out.println("2.双向更改");
            System.out.println("3.空场");
            int choice=in.nextInt();
            switch (choice){
                case 1:
                {
                    System.out.print("Enter Movie Title: ");
                    String movieTitle = scanner.nextLine();
                    Movie movie = findMovieByTitle(movieTitle);

                    if (movie == null) {
                        System.out.println("Movie not found.");
                        return;
                    }
                    MovieShowtime currentShowtime = findShowtimeByMovie(movie);

                    if (currentShowtime == null) {
                        System.out.println("Showtime not found.");
                        return;
                    }

                    System.out.print("Enter new Hall: ");
                    String newHall = scanner.nextLine();
                    System.out.print("Enter new Start Time (yyyy-MM-dd HH:mm): ");
                    String newStartTimeStr = scanner.nextLine();
                    System.out.print("Enter new Price: ");
                    double newPrice = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline

                    // Parse new start time
                    Date newStartTime = parseDate(newStartTimeStr);
// Check if the new showtime overlaps with existing showtimes in the same hall
                    if (!newHall.equals(currentShowtime.getHall()) || isShowtimeOverlapping(newHall, newStartTime, currentShowtime.getMovie().getDuration())) {
                        System.out.println("The selected time slot overlaps with an existing showtime in the same hall.");
                        return;
                    }
                    currentShowtime.setHall(newHall);
                    currentShowtime.setStartTime(newStartTime);
                    currentShowtime.setPrice(newPrice);
                    System.out.println("Showtime information updated!");
                }
                    break;
                case 2:
                {
                    listShowtimes();
                    System.out.println("你想交换那两场电影场次呢?,请输入待交换电影场次");
                    int num1=in.nextInt(),num2=in.nextInt();
                    Collections.swap(showtimes, num1-1, num2-1);
                }
                    break;
                case 3:
                    deleteMovie();
                    break;
                case 4:
                    running=false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

    }

    private void deleteShowtime() {
        System.out.println("===== Delete Showtime =====");
        System.out.print("Enter Movie Title: ");
        String movieTitle = scanner.nextLine();
        Movie movie = findMovieByTitle(movieTitle);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        MovieShowtime showtime = findShowtimeByMovie(movie);

        if (showtime == null) {
            System.out.println("Showtime not found.");
            return;
        }

        showtimes.remove(showtime);
        System.out.println("Showtime deleted!");
    }
    public String searchShowtime() {
        System.out.println("===== Search Showtime =====");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        System.out.println("===== Search Results =====");
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getDirector().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getMainActor().toLowerCase().contains(keyword.toLowerCase())) {
                MovieShowtime showtime = findShowtimeByMovie(movie);
                System.out.println(showtime);
            }
        }
        return keyword;
    }

    public void listShowtimes() {
            System.out.println("===== List of Showtimes =====");
        int count=1;
        for (MovieShowtime showtime : showtimes) {
            System.out.println(count);
            System.out.println(showtime);
            System.out.println();
            count++;
        }
    }

    public MovieShowtime findShowtimeByMovie(Movie movie) {
        for (MovieShowtime showtime : showtimes) {
            if (showtime.getMovie() == movie) {
                return showtime;
            }
        }
        return null;
    }
    private boolean isShowtimeOverlapping(String hall, Date newStartTime, int newDuration) {
        for (MovieShowtime showtime : showtimes) {
            if (showtime.getHall().equals(hall) && isTimeOverlapping(showtime.getStartTime(), showtime.getMovie().getDuration(), newStartTime, newDuration)) {
                return true;
            }
        }
        return false;
    }

    private boolean isTimeOverlapping(Date existingStartTime, int existingDuration, Date newStartTime, int newDuration) {
        Calendar existingEndTime = Calendar.getInstance();
        existingEndTime.setTime(existingStartTime);
        existingEndTime.add(Calendar.MINUTE, existingDuration);

        Calendar newEndTime = Calendar.getInstance();
        newEndTime.setTime(newStartTime);
        newEndTime.add(Calendar.MINUTE, newDuration);

        // Check for overlapping time ranges
        return newStartTime.before(existingEndTime.getTime()) && newEndTime.getTime().after(existingStartTime);
    }
    private Date parseDate(String dateString) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            return dateFormat.parse(dateString);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd HH:mm format.");
            return null;
        }
    }
    public void runMovieShowtime() {
        boolean running = true;

        while (running) {
            System.out.println("===== Movie Management System =====");
            System.out.println("1. Add Showtime");
            System.out.println("2. Update Showtime");
            System.out.println("3. Delete Showtime");
            System.out.println("4. List Showtime");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addShowtime();
                    break;
                case 2:
                    updateShowtime();
                    break;
                case 3:
                    deleteShowtime();
                    break;
                case 4:
                    listShowtimes();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    public void printSpecificShowtimeSeatMatrix() {
        System.out.print("Enter Movie Title: ");
        String movieTitle = scanner.nextLine();
        Movie movie = findMovieByTitle(movieTitle);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        MovieShowtime showtime = findShowtimeByMovie(movie);

        if (showtime == null) {
            System.out.println("Showtime not found.");
            return;
        }
FronDeskManage a=new FronDeskManage(7,12);
        //a.printSeatMatrix(showtime);
        a.printSeats(showtime);
    }
    public void printSpecificShowtimeSeatMatrix2(String movieTitle) {
        Movie movie = findMovieByTitle(movieTitle);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        MovieShowtime showtime = findShowtimeByMovie(movie);

        if (showtime == null) {
            System.out.println("Showtime not found.");
            return;
        }
        FronDeskManage a=new FronDeskManage(7,12);
        //a.printSeatMatrix(showtime);
        a.printSeats(showtime);
    }
    public void addseat(int row,int col,String name){
        for (MovieShowtime showtime : showtimes){
            String test=showtime.getMovie().getTitle();
            if(name.equals(test)){
              if (showtime.selectSeat(row, col)) {
                System.out.println("座位选择成功！");
              } else
              {
               System.out.println("座位选择失败。");
              }
                                   }
                                                }
         }

    }

