package ticket_booking_system.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Ticket {

    private String ticketId;
    private String userId;
    private String sourceStn;
    private String destinationStn;
    private String dateOfTravel;
    private Train train;


    public Ticket(){}

    public Ticket(String ticketId, String userId, String sourceStn,String destinationStn, String dateOfTravel, Train train){
        this.ticketId = ticketId;
        this.userId = userId;
        this.sourceStn = sourceStn;
        this.destinationStn = destinationStn;
        this.dateOfTravel = dateOfTravel;
        this.train = train;
    }

    public String getTicketInfo(){
        return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s .", ticketId, userId, sourceStn, destinationStn, dateOfTravel);
    }
}
