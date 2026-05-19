package entity;

public class Ticket {
    private String ticketNumber;
    private Sport sport;
    private Integer floor;
    private String entryTime;

    public Ticket(String ticketNumber, Sport sport, Integer floor, String entryTime) {
        this.ticketNumber = ticketNumber;
        this.sport = sport;
        this.floor = floor;
        this.entryTime = entryTime;
    }


}
