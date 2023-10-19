package MovieManage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MovieExcelDAO implements MovieDAO {
    private String filePath; // Excel 文件路径

    public MovieExcelDAO(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 假设电影数据在第一个工作表中

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue; // 跳过标题行
                }

                String title = row.getCell(0).getStringCellValue();
                String director = row.getCell(1).getStringCellValue();
                String mainActor = row.getCell(2).getStringCellValue();
                String plotSummary = row.getCell(3).getStringCellValue();
                int duration = (int) row.getCell(4).getNumericCellValue(); // 注意数据类型转换

                Movie movie = new Movie(title, director, mainActor, plotSummary, duration);
                movies.add(movie);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return movies;
    }

    @Override
    public void saveMovie(Movie movie) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // 假设电影数据在第一个工作表中
            movie.createExcelRow(sheet);

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void writeMoviesToFile(List<Movie> movies) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet(); // 创建新的工作表

            // 创建标题行
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Title");
            headerRow.createCell(1).setCellValue("Director");
            headerRow.createCell(2).setCellValue("MainActor");
            headerRow.createCell(3).setCellValue("PlotSummary");
            headerRow.createCell(4).setCellValue("Duration");

            // 写入电影数据
            int rowNum = 1;
            for (Movie movie : movies) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(movie.getTitle());
                row.createCell(1).setCellValue(movie.getDirector());
                row.createCell(2).setCellValue(movie.getMainActor());
                row.createCell(3).setCellValue(movie.getPlotSummary());
                row.createCell(4).setCellValue(movie.getDuration());
            }

            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}