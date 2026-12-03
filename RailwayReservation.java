import java.util.Scanner;


class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[10];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 10) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

        seats[seatNo - 1] = true;

        System.out.println("Seat " + seatNo + " booked successfully!");
    }
}

public class RailwayReservation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.println("RAILWAY RESERVATION SYSTEM");
            System.out.print("Enter seat number (1-10): ");

            int seatNo = sc.nextInt();

            r.reserveSeat(seatNo);
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
        }

        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}