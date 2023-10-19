package MovieManage;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static MovieManage.MovieManagementSystem.loadMoviesFromFile;

public class ShowtimeFileDAO implements ShowtimeDAO {
    private String filePath;

    public ShowtimeFileDAO(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<MovieShowtime> getAllShowtimes() {
        List<MovieShowtime> showtimes = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String movieTitle = parts[0].trim();
                    String hall = parts[1].trim();
                    Date startTime = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").parse(parts[2].trim());
                    double price = Double.parseDouble(parts[3].trim());
                    Movie movie = getMovieByTitle(movieTitle);

                    MovieShowtime showtime = new MovieShowtime(movie, hall, startTime, price,"seat_info.txt");
                    showtimes.add(showtime);
                }
            }
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }

        return showtimes;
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
    @Override
    public void deleteshowtime(MovieShowtime showtime) {
        // 1. 打开文本文件以读取 Showtime 信息
        List<MovieShowtime> showtimes = getAllShowtimes();

        // 2. 遍历文件中的 Showtime 记录，找到要删除的 Showtime 记录
        for (MovieShowtime existingShowtime : showtimes) {
            if (existingShowtime.getMovie().getTitle().equals(showtime.getMovie().getTitle()) &&
                    existingShowtime.getHall().equals(showtime.getHall()) &&
                    existingShowtime.getStartTime().equals(showtime.getStartTime())) {
                // 找到要删除的 Showtime 记录
                showtimes.remove(existingShowtime);
                break;
            }
        }

        // 3. 将新的 Showtime 列表写回到文本文件中，覆盖原有的文件内容
        saveShowtimesToFile(showtimes);
    }

    // 将 Showtime 列表保存到文本文件中
    public void saveShowtimesToFile(List<MovieShowtime> showtimes) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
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

}