package MovieManage;

import java.util.HashMap;
import java.util.Map;

public class TicketManager {
    private Map<String, MovieTicket> ticketMap; // 电子ID到电影票的映射

    public TicketManager() {
        ticketMap = new HashMap<>();
    }

    // 出票方法，生成电影票并添加到管理系统中
    public MovieTicket issueTicket(MovieShowtime showtime, String seatInfo,String tickettime) {
        // 生成电子ID（可以根据需要定义更复杂的生成方式）
        String ticketID = generateTicketID();
        System.out.println(ticketID);
        // 创建电影票并添加到管理系统
        MovieTicket ticket = new MovieTicket(ticketID, showtime, seatInfo,tickettime);
        ticketMap.put(ticketID, ticket);

        return ticket;
    }

    // 取票方法，通过电子ID查找电影票并返回相关信息
    public String retrieveTicketInfo(String ticketID) {
        if (ticketMap.containsKey(ticketID)) {
            MovieTicket ticket = ticketMap.get(ticketID);
            if (!ticket.isTaken()) {
                ticket.markAsTaken();
                return ticket.toString();
            } else {
                return "电影票已被取，不能重复取票。";
            }
        } else {
            return "无效的电子ID，请重新输入。";
        }
    }

    // 生成电子ID的示例方法（可以根据需要定义更复杂的生成方式）
    private String generateTicketID() {
        // 这里简单地使用当前时间的毫秒数作为电子ID
        return String.valueOf(System.currentTimeMillis());
    }
}