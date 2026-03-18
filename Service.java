
public class Service
{
    class ServiceNode
    {
        Passenger passenger;
        int flightId;
        ServiceNode link;

        ServiceNode(Passenger p,int fid)
        {
            passenger=p;
            flightId=fid;
            link=null;
        }
    }

    ServiceNode wheelchairHead=null;
    ServiceNode foodHead=null;

    public void addWheelchair(Passenger p,int flightId)
    {
        ServiceNode node=new ServiceNode(p,flightId);

        if(wheelchairHead==null)
            wheelchairHead=node;
        else
        {
            ServiceNode temp=wheelchairHead;

            while(temp.link!=null)
                temp=temp.link;

            temp.link=node;
        }
    }

    public void addFood(Passenger p,int flightId)
    {
        ServiceNode node=new ServiceNode(p,flightId);

        if(foodHead==null)
            foodHead=node;
        else
        {
            ServiceNode temp=foodHead;

            while(temp.link!=null)
                temp=temp.link;

            temp.link=node;
        }
    }

    public void displayWheelchair(int flightId)
    {
        ServiceNode temp=wheelchairHead;
        boolean found=false;

        System.out.println("\n============== WHEELCHAIR SERVICE PASSENGERS ==============");

        while(temp!=null)
        {
            if(temp.flightId==flightId)
            {
                Passenger p=temp.passenger;
                System.out.println(p.name+" (Ticket:"+p.ticketNumber+")");
                found=true;
            }
            temp=temp.link;
        }

        if(!found)
            System.out.println("No passengers opted for wheelchair service.");
    }

    public void displayFood(int flightId)
    {
        ServiceNode temp=foodHead;
        boolean found=false;

        System.out.println("\n================ FOOD SERVICE PASSENGERS ===================");

        while(temp!=null)
        {
            if(temp.flightId==flightId)
            {
                Passenger p=temp.passenger;
                System.out.println(p.name+" (Ticket:"+p.ticketNumber+")");
                found=true;
            }
            temp=temp.link;
        }

        if(!found)
            System.out.println("No passengers opted for food service.");
    }
}