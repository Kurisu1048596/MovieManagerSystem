package MovieManage;
import java.util.List;
public interface MovieDAO {
    List<Movie> getAllMovies();
    void saveMovie(Movie movie);
}
