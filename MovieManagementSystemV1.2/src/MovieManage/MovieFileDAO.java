package MovieManage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MovieFileDAO implements MovieDAO {
    private String filePath; // 文件路径
    public MovieFileDAO(String filePath) {
        this.filePath = filePath;
    }
    @Override
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String title = parts[0].trim();
                    String director = parts[1].trim();
                    String mainActor = parts[2].trim();
                    String plotSummary = parts[3].trim();
                    int duration = Integer.parseInt(parts[4].trim());
                    Movie movie = new Movie(title, director, mainActor, plotSummary, duration);
                    movies.add(movie);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return movies;
    }

    @Override
    public void saveMovie(Movie movie) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(movie.getTitle() + "," +
                    movie.getDirector() + "," +
                    movie.getMainActor() + "," +
                    movie.getPlotSummary() + "," +
                    movie.getDuration());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
