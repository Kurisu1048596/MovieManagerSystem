package MovieManage;
import java.util.Date;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class MovieShowtime {
    private int hallNumRows=7; // 电影厅的行数
    private int hallNumCols=12; // 电影厅的列数
    private List<Seat> seatsOccupied = new ArrayList<>();

    private class Seat {

        private int row;
        private int col;

        public Seat(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public int getRow() {
            return row;
        }

        public int getCol() {
            return col;
        }
    }
    // 添加座位到已占用集合
    public void addOccupiedSeat(int row, int col) {
        seatsOccupied.add(new Seat(row,col));
    }
    // 从已占用集合中移除座位
    public void removeOccupiedSeat(int row, int col) {
        seatsOccupied.removeIf(seat -> seat.getRow() == row && seat.getCol() == col);
    }

    public String[][] seatMatrix = new String[hallNumRows][hallNumCols];
    // 获取座位状态矩阵
    public String[][] getSeatMatrix() {

        // 初始化座位矩阵，"O" 表示空闲座位
        for (int row = 0; row < hallNumRows; row++) {
            for (int col = 0; col < hallNumCols; col++) {
                seatMatrix[row][col] = "O";
            }
        }

        // 根据已占用的座位信息更新座位矩阵
        for (Seat seat : seatsOccupied) {
            int row = seat.getRow();
            int col = seat.getCol();
            seatMatrix[row][col] = "X"; // "X" 表示已占用座位
        }

        return seatMatrix;
    }

    private Movie movie;
    private String hall;
    private Date startTime;
    private double price;
    private String seatInfoFilePath;
    public MovieShowtime(Movie movie, String hall, Date startTime, double price, String seatInfoFilePath) {
        this.movie = movie;
        this.hall = hall;
        this.startTime = startTime;
        this.price = price;
        this.seatInfoFilePath = seatInfoFilePath;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getHall() {
        return hall;
    }

    public void setHall(String hall) {
        this.hall = hall;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Movie: " + movie.getTitle() +
                "\nHall: " + hall +
                "\nStart Time: " + startTime +
                "\nPrice: $" + price;
    }
    public boolean selectSeat(int row, int col) {
        // 检查座位是否已被占用
        if (row >= 0 && row < hallNumRows && col >= 0 && col < hallNumCols) {
            if (getSeatMatrix()[row][col].equals("O")) {
                // 座位为空闲，可以选择
                addOccupiedSeat(row, col);
                getSeatMatrix();
                return true;
            } else {
                // 座位已被占用，不能选择
                System.out.println("座位已被占用，请选择其他座位。");
            }
        } else {
            // 无效的座位
            System.out.println("无效的座位。");
        }
        return false;
    }
    public void saveSeatInfoToFile(MovieShowtime showtime) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(seatInfoFilePath, true))) {
            String[][] seatMatrix = getSeatMatrix();
            writer.println(showtime);// 添加分隔符
            for (int row = 0; row < hallNumRows; row++) {
                for (int col = 0; col < hallNumCols; col++) {
                    writer.print(seatMatrix[row][col] + " ");
                }
                writer.println(); // 换行
            }

            writer.println("==== End of Seat Matrix ====");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void loadSeatMatrix(List<String> seatLines) {
        if (seatLines.size() != hallNumRows) {
            System.out.println("Invalid seat matrix data.");
            return;
        }

        for (int row = 0; row < hallNumRows; row++) {
            String[] seatStatus = seatLines.get(row).split(" ");
            if (seatStatus.length != hallNumCols) {
                System.out.println("Invalid seat matrix data.");
                return;
            }

            for (int col = 0; col < hallNumCols; col++) {
                seatMatrix[row][col] = seatStatus[col];
            }
        }
    }
}
