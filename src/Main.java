import exception.NoSeatAvailableException;
import exception.PassengerNotFoundException;
import exception.TicketNotFountException;
import exception.TrainNotfoundException;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
private static RailwaySystem railwaySystem = new RailwaySystem();
private static Scanner scanner= new Scanner(System.in);
    public static void main(String[] args) throws PassengerNotFoundException, NoSeatAvailableException, TrainNotfoundException, TicketNotFountException {
        railwaySystem.addTrain(new Train(101,"Chennai Express","Chennai","Bangalore",100));
        railwaySystem.addPassenger(new Passenger(1,"Yuva"));

        boolean running = true;
        while(running){
            printMenu();
            System.out.println("Enter your choice:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1:
                    addTrain();
                    break;
                case 2 :
                    addPassenger();
                    break;
                case 3:
                    searchTrain();
                    break;
                case 4 :
                    bookTicket();
                    break;
                case 5:
                    cancelTicket();
                    break;
                case 6:
                    viewTicket();
                    break;
                case 0:
                    running = false;
                    System.out.println("thank you");
                    break;
                default:
                    System.out.println("Invalid choice");

            }
        }

    }
    private  static void printMenu(){
        System.out.println("\n============Railway ticket Booking===========");
        System.out.println("1.Add Train");
        System.out.println("2.Add Passenger");
        System.out.println("3.Search Train");
        System.out.println("4.Book Ticket");
        System.out.println("5.Cancel ticket");
        System.out.println("6.View ticket");
        System.out.println("0.Exit");
    }
    private static void addTrain(){
        System.out.print("Enter the train ID:");
        int trainId= Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Train name:");
        String trainName = scanner.nextLine();
        System.out.print("Enter Source:");
        String source = scanner.nextLine();
        System.out.print("Enter destination:");;
        String destination = scanner.nextLine();
        System.out.println("Enter Total seats:");
        int totalSeats = Integer.parseInt(scanner.nextLine());

        Train train = new Train(trainId,trainName,source,destination,totalSeats);
        railwaySystem.addTrain(train);

    }
    private static void addPassenger(){
        System.out.print("Enter the passengerId:");
        int passengerId = Integer.parseInt(scanner.nextLine());
        System.out.print("enter the passengerName");
        String passengerName = scanner.nextLine();

        Passenger passenger = new Passenger(passengerId,passengerName);
        railwaySystem.addPassenger(passenger);
    }
    public static void searchTrain(){
        System.out.println("Enter the source");
        String source = scanner.nextLine();
        System.out.println("enter destination:");
        String destination= scanner.nextLine();
        railwaySystem.searchTrain(source,destination);
    }
    public static void bookTicket() throws PassengerNotFoundException, NoSeatAvailableException, TrainNotfoundException {
        System.out.println("Enter the Ticket Id:");
        int ticketId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Passenger Id:");
        int passengerId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the TrainId:");
        int trainId = Integer.parseInt(scanner.nextLine());
        railwaySystem.bookTicket(ticketId,passengerId,trainId);
    }
    private static void cancelTicket() throws TicketNotFountException {
        System.out.print("Enter the TicketId");
        int ticketId = Integer.parseInt(scanner.nextLine());
        railwaySystem.cancelTicket(ticketId);
    }
    private static void viewTicket() throws TicketNotFountException {
        System.out.println("Enter TickedId");
        int ticketId = Integer.parseInt(scanner.nextLine());
        railwaySystem.viewTicket(ticketId);
    }

}