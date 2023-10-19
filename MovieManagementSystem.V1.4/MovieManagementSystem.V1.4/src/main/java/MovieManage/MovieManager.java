package MovieManage;
import java.util.List;
public class MovieManager {
    private MovieDAO movieDAO;
    public MovieManager(MovieDAO movieDAO) {
        this.movieDAO = movieDAO;
    }
    public List<Movie> loadMovies() {
        return movieDAO.getAllMovies();
    }
    // 其他操作和管理电影的方法...
}