import exception.NoSeatAvailableException;
import exception.PassengerNotFoundException;
import exception.TicketNotFountException;
import exception.TrainNotfoundException;

import java.util.HashMap;
import java.util.Map;

public class RailwaySystem {
    private Map<Integer,Train> trains;
    private Map<Integer,Passenger> passengers;
    private Map<Integer,Ticket> tickets;

    public RailwaySystem(){
        trains= new HashMap<>();
        passengers = new HashMap<>();
        tickets = new HashMap<>();
    }
    public void addTrain(Train train){
        trains.put(train.getTrainId(),train);
        System.out.println("Train added successfully");

    }
    public void addPassenger(Passenger passenger){
        passengers.put(passenger.getPassengerId(),passenger);
        System.out.println("Passenger added successfully");
    }
    public void searchTrain(String source,String destination){
        boolean found = false;
        for(Train train:trains.values()){
            if(train.getSource().equalsIgnoreCase(source)&& train.getDestination().equalsIgnoreCase(destination)){
                System.out.println(train);
                found = true;
            }
        }
        if(!found){
            System.out.println("bo train available for this resource");
        }
    }
    public void bookTicket(int ticketId,int passengerId,int trainId)throws PassengerNotFoundException, TrainNotfoundException, NoSeatAvailableException{

       Passenger passenger=passengers.get(passengerId);

       if(passenger==null){
           throw new PassengerNotFoundException("Passenger Not found "+passengerId);
       }
       Train train = trains.get(trainId);
       if(train==null){
           throw new TrainNotfoundException("train not found"+trainId);
       }
       Ticket ticket = new Ticket(ticketId,passenger,train);
       tickets.put(ticketId,ticket);
       train.setAvailableSeats( train.getAvailableSeats() -1);
       System.out.println("Ticket booked Successfully");

    }
    public void cancelTicket(int ticketId) throws TicketNotFountException {
        Ticket ticket = tickets.get(ticketId);
        if(ticket== null){
            throw new TicketNotFountException("ticket not found"+ticketId);
        }
        if(ticket.getStatus().equals("Cancelled")){
            System.out.println("Ticket already cancelled");
        }
        ticket.setStatus("cancelled");
        Train train = ticket.getTrain();
        train.setAvailableSeats(train.getAvailableSeats()+1);
        System.out.println("Ticket cancelled successfully");
    }
    public void viewTicket(int ticketId) throws  TicketNotFountException {
        Ticket ticket=tickets.get(ticketId);
        if(ticket==null){
            throw new TicketNotFountException("Ticket not found "+ticketId);
        }
        System.out.println(ticket);
    }

}
