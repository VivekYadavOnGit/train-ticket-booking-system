package ticket_booking_system.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class User {

    private String name;
    private String password;
    private String hashedPassword;
    private String userId;
    private List<Ticket> ticketBooked;


    public User(String name, String password, String hashedPassword, List<Ticket> tickedBooked, String userId){
        this.name = name;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.ticketBooked = tickedBooked;
        this.userId =userId;
    }


    public User(){}

    public void printTickets(){
        for(int i = 0; i < ticketBooked.size(); i++){
            System.out.println(ticketBooked.get(i).getTicketInfo());
        }
    }


}