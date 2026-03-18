
import java.util.LinkedList;
import java.util.Queue;

public class Boarding {

    Queue<Passenger> boardingQueue = new LinkedList<>();

    public void addToBoarding(Passenger p)
    {
        boardingQueue.add(p);
        System.out.println("Passenger added to boarding queue: " + p.name);
    }

    public void boardPassenger()
    {
        if(boardingQueue.isEmpty())
        {
            System.out.println("No passengers in boarding queue.");
            return;
        }

        Passenger p = boardingQueue.remove();

        System.out.println("Boarded: " + p.name + " Ticket:" + p.ticketNumber);
    }

    public void displayBoarding()
    {
        if(boardingQueue.isEmpty())
        {
            System.out.println("Boarding queue is empty.");
            return;
        }

        for(Passenger p : boardingQueue)
        {
            System.out.println(p.name+" (Ticket:"+p.ticketNumber+")");
        }
    }
}