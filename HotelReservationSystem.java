import java.util.*;

class Room {
    int roomNumber;
    boolean isBooked;
    String customerName;

    Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.isBooked = false;
        this.customerName = "";
    }
}

public class HotelReservationSystem {
    static List<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize hotel with 10 rooms
        for (int i = 1; i <= 10; i++) {
            rooms.add(new Room(i));
        }

        System.out.println("Welcome to Hotel Reservation System!");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int roomNum = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    bookRoom(roomNum, name);
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelNum = sc.nextInt();
                    cancelReservation(cancelNum);
                    break;

                case 4:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void viewAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber);
            }
        }
    }

    public static void bookRoom(int roomNum, String name) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNum) {
                if (!r.isBooked) {
                    r.isBooked = true;
                    r.customerName = name;
                    System.out.println("Room " + roomNum + " booked successfully for " + name);
                } else {
                    System.out.println("Room " + roomNum + " is already booked!");
                }
                return;
            }
        }
        System.out.println("Invalid room number!");
    }

    public static void cancelReservation(int roomNum) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNum) {
                if (r.isBooked) {
                    r.isBooked = false;
                    System.out.println("Reservation for Room " + roomNum + " cancelled.");
                } else {
                    System.out.println("Room " + roomNum + " is not booked!");
                }
                return;
            }
        }
        System.out.println("Invalid room number!");
    }
}