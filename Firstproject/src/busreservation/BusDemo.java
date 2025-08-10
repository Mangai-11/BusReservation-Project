package busreservation;

import java.util.ArrayList;
import java.util.Scanner;

public class BusDemo {
//new
    public static void main(String[] args) {
        ArrayList<Bus> buses = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        buses.add(new Bus(1, true, 2));
        buses.add(new Bus(2, false, 2));
        buses.add(new Bus(3, false, 2));

        Scanner scanner = new Scanner(System.in);

        System.out.println("Available buses:");
        for (Bus bus : buses) {
            bus.displayBusInfo();
        }

        while (true) {
            System.out.print("Enter 1 to Book or 2 to Exit: ");
            if (!scanner.hasNextLine()) {
                System.out.println("No input detected. Exiting.");
                break;
            }

            String line = scanner.nextLine().trim();
            int userOpt;
            try {
                userOpt = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                continue;
            }

            if (userOpt == 1) {
                Booking booking = new Booking();
                if (booking.isAvailable(bookings, buses)) {
                    bookings.add(booking);
                    System.out.println("Your booking is confirmed!");
                } else {
                    System.out.println("Sorry!! Bus is full");
                }
            } else if (userOpt == 2) {
                System.out.println("Exiting. Thank you!");
                break;
            } else {
                System.out.println("Please enter either 1 or 2.");
            }
        }

        // Optionally close scanner if further input is not needed
        // scanner.close();
    }
}
