
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Flight flights[] = new Flight[100];
        int count = Flight.loadFromFile(flights);

        Service services = new Service();

        int choice;

        do{
            System.out.println("\n===== MENU =====");
            System.out.println("1.Add Flight 2.Display Flights 3.Book Ticket");
            System.out.println("4.Display Passengers 5.Search Passenger");
            System.out.println("6.Delete Passenger 7.Sort Age 8.Sort Name");
            System.out.println("9.Search Route 10.Undo Delete");
            System.out.println("11.Wheelchair 12.Food");
            System.out.println("13.Board 14.Show Queue");
            System.out.println("15.Gate 16.Show Gates 17.Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.print("ID: "); int id=sc.nextInt(); sc.nextLine();
                    System.out.print("Company: "); String c=sc.nextLine();
                    System.out.print("Source: "); String s=sc.nextLine();
                    System.out.print("Dest: "); String d=sc.nextLine();
                    System.out.print("Dep: "); String dp=sc.nextLine();
                    System.out.print("Arr: "); String ar=sc.nextLine();
                    System.out.print("Fare: "); double f=sc.nextDouble();

                    count = Flight.addFlightSorted(flights,count,
                            new Flight(id,c,s,d,dp,ar,f));
                    break;

                case 17:
                    Flight.saveToFile(flights,count);
                    System.out.println("Saved. Exit.");
                    break;
            }

        }while(choice!=17);

        sc.close();
    }
}