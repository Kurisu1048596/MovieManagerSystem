package MovieManage;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

class Seat {
    private boolean reserved;

    public Seat() {
        reserved = false;
    }


    public void reserve() {
        reserved = true;
    }

    public void cancelReservation() {
        reserved = false;
    }
}
public class FronDeskManage {
    private Seat[][] seats;
    public Timer seatReservationTimer;
    private TimerTask currentReservationTimer;
    private boolean[][] seatPaymentStatus;
    public void setSeatPaymentStatus(int row, int seatNumber, boolean received) {
        if (row >= 0 && row < 7 && seatNumber >= 0 && seatNumber < 12) {
            seatPaymentStatus[row][seatNumber] = received;
        }
    }

    public boolean makePaymentForSeat(FronDeskManage frontDeskManager,MovieShowtime showtime) {
        Scanner scanner = new Scanner(System.in);

        // 打印当前座位表
        System.out.println("当前座位表：");
        printSeats(showtime);

        // 提示用户输入要付款的座位
        System.out.print("请输入要付款的座位的行号和座位号（例如，1 2）：");

        int row = scanner.nextInt();
        int seatNumber = scanner.nextInt();

        // 检查座位是否有效
        if (row >= 1 && row <= 7 && seatNumber >= 1 && seatNumber <= 12) {
            // 设置座位的付款状态为已收到
            frontDeskManager.setSeatPaymentStatus(row - 1, seatNumber - 1, true); // 注意数组索引从0开始
            System.out.println("座位付款状态已更新为已收到。");
            return  true;
        } else {
            System.out.println("无效的座位号，请重新输入。");
            return false;
        }
    }
    public FronDeskManage(int numRows, int numSeatsPerRow) {
        seatReservationTimer = new Timer();
        seatPaymentStatus = new boolean[numRows][numSeatsPerRow];
        seats = new Seat[numRows][numSeatsPerRow];
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numSeatsPerRow; j++) {
                seats[i][j] = new Seat();
            }
        }
        seatReservationTimer = new Timer();
        for(int i=0;i<7;i++)
            for(int j=0;j<12;j++) {
                seatPaymentStatus[i][j]=false;
            }
    }
    public boolean reserveSeat(int row, int seatNumber, MovieShowtime showtime) {
        // 检查座位是否有效
        if (row >= 0 && row < seats.length && seatNumber >= 0 && seatNumber < seats[0].length) {
            // 获取座位状态矩阵
            String[][] seatMatrix = showtime.getSeatMatrix();

            // 检查座位是否已被占用
            if (seatMatrix[row][seatNumber].equals("O")) {
                // 座位为空闲，可以预订
                showtime.addOccupiedSeat(row,seatNumber);
                seats[row][seatNumber].reserve();
                System.out.println("座位预订成功！");

                // 打印座位表，显示预订情况
                printSeats(showtime);
                // 启动计时器，在两分钟后检查付款状态
                if (currentReservationTimer != null) {
                    currentReservationTimer.cancel();
                }
                currentReservationTimer = new TimerTask(){
                    @Override
                    public void run() {
                        // 检查是否付款
                        if (!seatPaymentStatus[row][seatNumber]) {
                            System.out.println("付款未收到，取消预订...");
                            // 取消预订，将座位的reserved状态改为false
                            seats[row][seatNumber].cancelReservation();
                            showtime.removeOccupiedSeat(row,seatNumber);
                            // 打印座位表，显示释放座位后的状态
                            printSeats(showtime);
                        }
                    }
                }; seatReservationTimer.schedule(currentReservationTimer, 2 * 60 * 1000); // 2分钟，以毫秒为单位

                // 告知用户进行付款操作或退出当前界面
                System.out.println("请在两分钟内完成付款，否则座位将被释放。");
                return true;
            } else {
                // 座位已被占用，不能预订
                System.out.println("座位已被占用，预订失败。");
            }
        } else {
            // 无效的座位
            System.out.println("无效的座位，预订失败。");
        }
        return false;
    }


    public void printSeats(MovieShowtime showtime) {
        System.out.println("===== Seat Matrix for Movie: " + showtime.getMovie().getTitle() + " =====");

        String[][] seatMatrix = showtime.getSeatMatrix();
        int numRows = seatMatrix.length;
        int numCols = seatMatrix[0].length;

        // 打印列头
        System.out.print("   ");
        for (int col = 0; col < numCols; col++) {
            if (col < 9)
                System.out.print((col + 1) + "   ");
            else
                System.out.print((col + 1) + "  ");
        }
        System.out.println();

        // 打印座位矩阵
        for (int row = 0; row < numRows; row++) {
            System.out.print((row + 1) + "  ");
            for (int col = 0; col < numCols; col++) {
                char status = seatMatrix[row][col].equals("X") ? 'X' : 'O';
                System.out.print(status + "   ");
            }
            System.out.println();
        }
    }

}
