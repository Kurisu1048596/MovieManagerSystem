package MovieManage;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class TicketHistoryManager {
    private List<TicketHistoryEntry> historyEntries; // 购票历史记录

    public TicketHistoryManager() {
        historyEntries = new ArrayList<>();
    }

    // 记录购票历史
    public void recordTicketPurchase(String userName, MovieTicket ticket) {
        TicketHistoryEntry entry = new TicketHistoryEntry(userName, ticket);
        historyEntries.add(entry);
    }

    // 查看用户的购票历史
    public void viewTicketHistory(String userName) {
        System.out.println("购票历史记录 for 用户: " + userName);
        for (TicketHistoryEntry entry : historyEntries) {
            if (entry.getUserName().equals(userName)) {
                System.out.println("购票时间: " + entry.getPurchaseTime());
                System.out.println("电影票信息:");
                System.out.println(entry.getTicketInfo());
                System.out.println("------------------------");
            }
        }
    }
}
class TicketHistoryEntry {
    private String userName; // 用户名
    private String purchaseTime; // 购票时间
    private MovieTicket ticket; // 购买的电影票

    public TicketHistoryEntry(String userName, MovieTicket ticket) {
        this.userName = userName;
        this.ticket = ticket;
        this.purchaseTime = ticket.tickettime(); // 购票时间为当前时间
    }

    public String getUserName() {
        return userName;
    }

    public String getPurchaseTime() {
        return purchaseTime;
    }

    public MovieTicket getTicket() {
        return ticket;
    }

    // 获取电影票信息的方法
    public String getTicketInfo() {
        return ticket.toString();
    }
}