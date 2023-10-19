package MovieManage;

public class MovieTicket {
    private String ticketID; // 电影票的唯一ID
    private MovieShowtime showtime; // 放映信息
    private String seatInfo; // 座位信息
    private String tickettime; // 购票时间
    private boolean isTaken; // 是否已取票

    public MovieTicket(String ticketID, MovieShowtime showtime, String seatInfo,String tickettime) {
        this.ticketID = ticketID;
        this.showtime = showtime;
        this.seatInfo = seatInfo;
        this.tickettime = tickettime;
        this.isTaken = false; // 默认电影票未被取出
    }

    public String tickettime() {
        return tickettime;
    }

    public MovieShowtime getShowtime() {
        return showtime;
    }

    public String getSeatInfo() {
        return seatInfo;
    }

    public boolean isTaken() {
        return isTaken;
    }

    public void markAsTaken() {
        isTaken = true;
    }

    @Override
    public String toString() {
        return "电影票ID: " + ticketID +
                "\n购票时间: " + tickettime +
                "\n放映厅: " + showtime.getHall() +
                "\n放映时间: " + showtime.getStartTime() +
                "\n片名: " + showtime.getMovie().getTitle() +
                "\n座位信息: " + seatInfo +
                "\n是否已取票: " + (isTaken ? "是" : "否");
    }
}