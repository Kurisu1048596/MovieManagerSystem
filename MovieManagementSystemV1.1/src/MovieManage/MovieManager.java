package MovieManage;
import java.util.List;
public class MovieManager {
    private MovieDAO movieDAO;
    public MovieManager(MovieDAO movieDAO) {
        this.movieDAO = movieDAO;
    }
    public void saveMovies(List<Movie> movies) {
        for (Movie movie : movies) {
            movieDAO.saveMovie(movie);
        }
    }
    public List<Movie> loadMovies() {
        return movieDAO.getAllMovies();
    }
    // 其他操作和管理电影的方法...
}