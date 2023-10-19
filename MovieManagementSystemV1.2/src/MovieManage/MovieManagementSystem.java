package MovieManage;
import java.io.*;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
public class MovieManagementSystem {
    Scanner in=new Scanner(System.in);
    public static List<Movie> movies = loadMoviesFromFile("movies.txt");
    static MovieDAO movieDAO = new MovieFileDAO("movies.txt");
    static MovieManager movieManager = new MovieManager(movieDAO);
    public static List<Movie> loadedMovies = movieManager.loadMovies();
    private Scanner scanner = new Scanner(System.in);
    public static List<Movie> loadMoviesFromFile(String filePath) {
        List<Movie> movies = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // 假设属性之间用逗号分隔
                if (parts.length == 5) { // 假设有5个属性：标题，导演，主演，剧情简介，时长
                    String title = parts[0];
                    String director = parts[1];
                    String mainActor = parts[2];
                    String plotSummary = parts[3];
                    int duration = Integer.parseInt(parts[4]);

                    // 创建电影对象并添加到列表
                    Movie movie = new Movie(title, director, mainActor, plotSummary, duration);
                    movies.add(movie);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return movies;
    }//从文本文件加载电影数据
    public void refresh(){
         movies = loadMoviesFromFile("movies.txt");
        loadedMovies= loadMoviesFromFile("movies.txt");
    }//刷新文本状态
    public void saveMoviesToFile(String filePath, List<Movie> movies) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Movie movie : movies) {
                String line = movie.getTitle() + "," +
                        movie.getDirector() + "," +
                        movie.getMainActor() + "," +
                        movie.getPlotSummary() + "," +
                        movie.getDuration();
                writer.write(line);
                writer.newLine(); // 换行，每个电影一行
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }//保存当前状态到文本
    public void runMovie() {
        boolean running = true;
        while (running) {
            refresh();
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
        for (Movie movie : loadedMovies) {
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
       saveMoviesToFile("movies.txt",movies);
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
                saveMoviesToFile("movies.txt",movies);
                return;
            }
        }
        System.out.println("Movie not found.");
    }

    private void deleteMovie() {
        System.out.println("===== Delete Movie =====");
        System.out.print("Enter Title of the movie to delete: ");
        String title = scanner.nextLine();
        Movie movieToDelete = null;
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                movieToDelete = movie;
                break;
            }
        }
        if (movieToDelete != null) {
            movies.remove(movieToDelete);
            System.out.println("电影 " + title + " 已删除。");

            // 保存更新后的电影列表到文件
            saveMoviesToFile("movies.txt", movies);
        } else {
            System.out.println("未找到电影 " + title + "，无法删除。");
        }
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
    ShowtimeDAO showtimeDAO = new ShowtimeFileDAO("showtimes.txt");
    List<MovieShowtime> showtimes = showtimeDAO.getAllShowtimes();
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

        MovieShowtime showtime = new MovieShowtime(movie, hall, startTime, price,"seat_info.txt");
        showtimes.add(showtime);
        showtimeDAO.saveShowtimesToFile(showtimes);
        showtimes = showtimeDAO.getAllShowtimes();
        System.out.println("Showtime added successfully!");
    }

    private void updateShowtime() {
        System.out.println("===== Update Showtime =====");
        boolean running = true;
        List<MovieShowtime> showtimes = showtimeDAO.getAllShowtimes();

        while (running) {
            System.out.println("1.单一更改");
            System.out.println("2.双向更改");
            System.out.println("3.空场");
            System.out.println("4.退出");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: {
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
                    if (newHall.equals(currentShowtime.getHall()) || isShowtimeOverlapping( newHall, newStartTime, movie.getDuration())) {
                        System.out.println("The selected time slot overlaps with an existing showtime in the same hall.");
                        return;
                    }

                    currentShowtime.setHall(newHall);
                    currentShowtime.setStartTime(newStartTime);
                    currentShowtime.setPrice(newPrice);
                    System.out.println("Showtime information updated!");
                    saveShowtimesToFile(showtimes); // 保存更新后的 Showtime 列表到文件
                }
                break;
                case 2: {
                    listShowtimes();
                    System.out.println("你想交换那两场电影场次呢?,请输入待交换电影场次");
                    int num1 = scanner.nextInt();
                    int num2 = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    Collections.swap(showtimes, num1 - 1, num2 - 1);
                    saveShowtimesToFile(showtimes); // 保存更新后的 Showtime 列表到文件
                }
                break;
                case 3:
                    deleteShowtime();
                    saveShowtimesToFile(showtimes); // 保存更新后的 Showtime 列表到文件
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    // 保存 Showtime 列表到文件
    private void saveShowtimesToFile(List<MovieShowtime> showtimes) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("showtimes.txt"))) {
            for (MovieShowtime showtime : showtimes) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
                String startTimeString = dateFormat.format(showtime.getStartTime());

                writer.write(showtime.getMovie().getTitle() + "," +
                        showtime.getHall() + "," +
                        startTimeString + "," +
                        showtime.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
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

        //showtimes.remove(showtime);
        showtimeDAO.deleteshowtime(showtime);
        showtimes = showtimeDAO.getAllShowtimes();
        System.out.println("Showtime deleted!");
    }
    public String searchShowtime() {
        System.out.println("===== Search Showtime =====");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        List<MovieShowtime> showtimes = showtimeDAO.getAllShowtimes();

        System.out.println("===== Search Results =====");
        for (MovieShowtime showtime : showtimes) {
            Movie movie = showtime.getMovie();
            if (movie.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getDirector().toLowerCase().contains(keyword.toLowerCase()) ||
                    movie.getMainActor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(showtime);
            }
        }

        return keyword;
    }

    public void listShowtimes() {
            System.out.println("===== List of Showtimes =====");
        showtimes = showtimeDAO.getAllShowtimes();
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
            if (getMovieByTitle(showtime.getMovie().getTitle()).equals(movie)) {
                return showtime;
            }
        }
        return null;
    }

    public Movie getMovieByTitle(String title) {
        List<Movie> movies = loadMoviesFromFile("movies.txt");
        for (Movie movie : movies) {
            if (movie.getTitle().equals(title)) {
                return movie;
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
    private String seatInfoFilePath = "seat_info.txt"; // 座位信息文件路径
    // 其他属性和方法...
    public void loadSeatInfoFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(seatInfoFilePath))) {
            String line;
            MovieShowtime currentShowtime = null;
            List<String> seatLines = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                if (line.equals("==== End of Seat Matrix ====666")) {
                    // 创建新的 MovieShowtime 实例并加载座位信息
                    if (currentShowtime != null) {
                        currentShowtime.loadSeatMatrix(seatLines);
                    }
                    seatLines.clear();
                } else {
                    seatLines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }


