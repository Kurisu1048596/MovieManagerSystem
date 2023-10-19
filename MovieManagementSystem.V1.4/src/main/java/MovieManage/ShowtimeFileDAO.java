package MovieManage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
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

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 假设 Showtimes 存储在工作表的第一个表格

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    // 跳过标题行
                    continue;
                }

                String movieTitle = row.getCell(0).getStringCellValue();
                String hall = row.getCell(1).getStringCellValue();
                Date startTime = row.getCell(2).getDateCellValue();
                double price = row.getCell(3).getNumericCellValue();

                Movie movie = getMovieByTitle(movieTitle);

                if (movie != null) {
                    MovieShowtime showtime = new MovieShowtime(movie, hall, startTime, price, "seat_info.txt");
                    showtimes.add(showtime);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return showtimes;
    }

    @Override
    public void deleteshowtime(MovieShowtime showtime) {
        List<MovieShowtime> showtimes = getAllShowtimes();
        showtimes.removeIf(existingShowtime -> existingShowtime.equals(showtime));
        saveShowtimesToFile(showtimes);
    }

    // 获取电影信息
    public Movie getMovieByTitle(String title) {
        List<Movie> movies = loadMoviesFromFile("movies.xlsx");
        for (Movie movie : movies) {
            if (movie.getTitle().equals(title)) {
                return movie;
            }
        }
        return null;
    }

    // 将 Showtime 列表保存到 Excel 文件中
    public void saveShowtimesToFile(List<MovieShowtime> showtimes) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet(); // 创建新的工作表

            // 创建标题行
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("MovieTitle");
            headerRow.createCell(1).setCellValue("Hall");
            headerRow.createCell(2).setCellValue("StartTime");
            headerRow.createCell(3).setCellValue("Price");

            // 写入 Showtime 数据
            int rowNum = 1;
            for (MovieShowtime showtime : showtimes) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(showtime.getMovie().getTitle());
                row.createCell(1).setCellValue(showtime.getHall());

                Cell dateCell = row.createCell(2);
                CellStyle dateCellStyle = workbook.createCellStyle();
                CreationHelper createHelper = workbook.getCreationHelper();
                dateCellStyle.setDataFormat(createHelper.createDataFormat().getFormat("yyyy-MM-dd HH:mm:ss"));
                dateCell.setCellValue(showtime.getStartTime());
                dateCell.setCellStyle(dateCellStyle);

                row.createCell(3).setCellValue(showtime.getPrice());
            }

            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}