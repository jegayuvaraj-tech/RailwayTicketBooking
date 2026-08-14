public class Ticket {
    private int ticketId;
    private Passenger passenger;
    private Train train;
    private String status;



    public Ticket(int ticketId, Passenger passenger, Train train) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.train = train;
        this.status = "CONFIRMED";
    }



    public Passenger getPassenger() {
        return passenger;
    }

    public int getTicketId() {
        return ticketId;
    }

    public Train getTrain() {
        return train;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }



    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", passenger=" + passenger +
                ", train=" + train +
                ", status='" + status + '\'' +
                '}';
    }

}
