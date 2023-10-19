package MovieManage;

public class FrontDesk extends User {
    public FrontDesk(String username, String password, String telephone, String id, String data, String email,String userType) {
        super(username, password, telephone, id, data, email,userType);
    }

    public void FrontDeskControl(boolean running) {
        while (running) {
            System.out.println("1. List Movies");
            System.out.println("2. List Show time");
            System.out.println("3. List Seats");
            System.out.println("4. Sell Tickets");
            System.out.println("5. Exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    system.listMovies();
                    break;
                case 2:
                    system.listShowtimes();
                    break;
                case 3:
                    system.printSpecificShowtimeSeatMatrix();
                    break;
                case 4:
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
