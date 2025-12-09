import java.util.Scanner;

/**
 * Main class for seat reservation system
 */
public class SeatReservation {
    /**
     * Main method
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Airplane airplane = new Airplane("seatmap.txt");
        Scanner scanner = new Scanner(System.in);

        System.out.println(airplane);

        while (true) {
            System.out.println("Please select an operation:");
            System.out.println("1: Reserve a seat");
            System.out.println("2: Free a seat");
            System.out.println("3: Quit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 3) {
                airplane.saveMap("seatmap.txt");
                System.out.println("Thank you for using my airplane seat reservation program");
                break;
            }

            System.out.println("Enter a seat number:");
            String seatNumber = scanner.nextLine();

            try {
                if (choice == 1) {
                    if (airplane.reserveSeat(seatNumber)) {
                        System.out.println("Seat " + seatNumber + " successfully reserved.");
                    } else {
                        System.out.println("Seat " + seatNumber + " already reserved.");
                    }
                } else if (choice == 2) {
                    if (airplane.freeSeat(seatNumber)) {
                        System.out.println("Seat " + seatNumber + " successfully freed.");
                    } else {
                        System.out.println("Seat " + seatNumber + " already freed.");
                    }
                }
                System.out.println(airplane);
            } catch (InvalidSeatException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}