public class Passenger {
    private int passengerId ;
    private String passengerName;

    public Passenger(int passengerId, String passengerName) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
    }


    public String getPassengerName() {
        return passengerName;
    }

    public int getPassengerId() {
        return passengerId;
    }


    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId=" + passengerId +
                ", passengerName='" + passengerName + '\'' +
                '}';
    }



}
