package MovieManage;

import java.util.List;

public interface ShowtimeDAO {
    List<MovieShowtime> getAllShowtimes();
    void saveShowtimesToFile(List<MovieShowtime> showtimes);
    void deleteshowtime(MovieShowtime showtime);
}