import java.util.*;

class Room {
    int number;
    String type;
    boolean booked;

    Room(int number, String type) {
        this.number = number;
        this.type = type;
        this.booked = false;
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        int choice;

        do {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    for(Room r : rooms) {
                        System.out.println("Room " + r.number + 
                        " (" + r.type + ") - " + 
                        (r.booked ? "Booked" : "Available"));
                    }
                    break;

                case 2:
                    System.out.print("Enter room number: ");
                    int bookNo = sc.nextInt();
                    for(Room r : rooms) {
                        if(r.number == bookNo && !r.booked) {
                            r.booked = true;
                            System.out.println("Room booked successfully!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter room number: ");
                    int cancelNo = sc.nextInt();
                    for(Room r : rooms) {
                        if(r.number == cancelNo && r.booked) {
                            r.booked = false;
                            System.out.println("Booking cancelled!");
                        }
                    }
                    break;
            }

        } while(choice != 4);
    }
}
