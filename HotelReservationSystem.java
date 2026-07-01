import java.io.*;
import java.util.*;

class Room {
    int roomNo;
    String category;
    double price;
    boolean available;

    Room(int roomNo, String category, double price) {
        this.roomNo = roomNo;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    public String toString() {
        return roomNo + " - " + category + " - Rs." + price +
                " - " + (available ? "Available" : "Booked");
    }
}

class Booking {
    String name;
    int roomNo;
    String category;
    double amount;

    Booking(String name, int roomNo, String category, double amount) {
        this.name = name;
        this.roomNo = roomNo;
        this.category = category;
        this.amount = amount;
    }

    public String toString() {
        return name + "," + roomNo + "," + category + "," + amount;
    }
}

class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 4000));
        rooms.add(new Room(202, "Deluxe", 4000));
        rooms.add(new Room(301, "Suite", 7000));
    }

    void searchRoom(String type) {
        for(Room r : rooms) {
            if(r.category.equalsIgnoreCase(type) && r.available)
                System.out.println(r);
        }
    }

    void bookRoom(String name, int roomNo) {

        for(Room r : rooms) {

            if(r.roomNo == roomNo && r.available) {

                System.out.println("Payment Processing...");

                System.out.println("Payment Successful");

                Booking b = new Booking(
                        name,
                        r.roomNo,
                        r.category,
                        r.price
                );

                bookings.add(b);
                r.available = false;

                saveFile();

                System.out.println("Room Booked Successfully!");
                return;
            }
        }

        System.out.println("Room not available");
    }


    void cancelBooking(int roomNo) {

        for(Booking b : bookings) {

            if(b.roomNo == roomNo) {

                for(Room r : rooms) {
                    if(r.roomNo == roomNo)
                        r.available = true;
                }

                bookings.remove(b);
                saveFile();

                System.out.println("Booking Cancelled");
                return;
            }
        }

        System.out.println("Booking not found");
    }


    void viewBookings() {

        if(bookings.isEmpty()){
            System.out.println("No Bookings");
        }

        for(Booking b : bookings){
            System.out.println(
            "Name: " + b.name +
            "\nRoom: " + b.roomNo +
            "\nCategory: " + b.category +
            "\nAmount: Rs." + b.amount+
            "\n----------------");
        }
    }


    void saveFile(){

        try{

            FileWriter fw =
            new FileWriter("bookings.txt");

            for(Booking b : bookings)
                fw.write(b+"\n");

            fw.close();

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}


public class HotelReservationSystem {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        while(true){

            System.out.println("\n--- HOTEL RESERVATION SYSTEM ---");
            System.out.println("1.Search Room");
            System.out.println("2.Book Room");
            System.out.println("3.Cancel Booking");
            System.out.println("4.View Booking");
            System.out.println("5.View Rooms");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int ch=sc.nextInt();


            switch(ch){

            case 1:
                System.out.print("Enter Category: ");
                String c=sc.next();
                hotel.searchRoom(c);
                break;


            case 2:
                System.out.print("Enter Name: ");
                String name=sc.next();

                System.out.print("Enter Room No: ");
                int r=sc.nextInt();

                hotel.bookRoom(name,r);
                break;


            case 3:
                System.out.print("Enter Room No: ");
                int room=sc.nextInt();

                hotel.cancelBooking(room);
                break;


            case 4:
                hotel.viewBookings();
                break;


            case 5:
                for(Room rm:hotel.rooms)
                    System.out.println(rm);
                break;


            case 6:
                System.exit(0);


            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}