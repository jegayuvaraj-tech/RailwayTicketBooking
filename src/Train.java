public class Train {
    private int trainId;
    private String trainName;
    private String source ;
    private String destination;
    private int totalSeats;
    private int availableSeats;


    public Train(int trainId,String trainName,String source ,String destination,int totalSeats){
        this.trainId=trainId;
        this .trainName= trainName;
        this.source=source;
        this.destination=destination;
        this.totalSeats=totalSeats;
        this.availableSeats=availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {

        this.availableSeats = availableSeats;
    }
    public int getTotalSeats() {

        return totalSeats;
    }

    public int getTrainId() {

        return trainId;
    }

    public String getTrainName() {

        return trainName;
    }

    public String getSource() {

        return source;
    }

    public String getDestination() {

        return destination;
    }

    public int getAvailableSeats() {

        return availableSeats;
    }




    @Override
    public String toString() {
        return "Train{" +
                "trainId='" + trainId + '\'' +
                ", trainName='" + trainName + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", totalSeats=" + totalSeats +
                ", availableSeats=" + availableSeats +
                '}';
    }

}
