public class Train {
    private int trainId;
    private String name;
    private String source;
    private  String destination;
    private int totalSeats;
    private int avaialableSeats;
    public Train(int id, String name, String source, String destination, int totalSeats) {
        this.trainId = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.avaialableSeats = totalSeats;
    }

    public void setId(int id) {
        this.trainId = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public void setAvaialableSeats(int avaialableSeats) {
        this.avaialableSeats = avaialableSeats;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvaialableSeats() {
        return avaialableSeats;
    }


    public boolean bookSeats(int count){
        if (count<=avaialableSeats){
            avaialableSeats-=count;
            return  true;
        }
        return false;
    }

    public void cancelSeats(int count){
        avaialableSeats+=count;
    }

    @Override
    public String toString() {
        return trainId + " | "+name+" | "+source+" -> "+ destination+" Seats Available: "+ avaialableSeats;
    }



}
