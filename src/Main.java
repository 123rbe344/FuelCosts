import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double galls = 0.0;
        double mpg = 0.0;
        double PPG = 0.0;
        boolean done;
        String trash;
        done = false;

        do {
            System.out.print("Gallons of gas in the tank ");
            if (in.hasNextDouble()) {
                galls = in.nextDouble();
                in.nextLine();
                if (galls > 0) {
                    done = true;
                } else {
                    System.out.println("Gallons must be greater than 0.");
                }
            } else {
                trash = in.nextLine();
                System.out.println("You Put " + trash);
                System.out.println("You need a valid num");
            }
        } while (!done);

        done = false;
        do {
            System.out.print("fuel efficiency ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();
                if (mpg > 0) {
                    done = true;
                } else {
                    System.out.println("MPG must be greater than 0.\n");
                }
            } else {
                trash = in.nextLine();
                System.out.println("You put " + trash);
                System.out.println("You need a valid num");
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Price of gas per gallon: ");
            if (in.hasNextDouble()) {
                PPG = in.nextDouble();
                in.nextLine();
                if (PPG >= 0) {
                    done = true;
                } else {
                    System.out.println("Price cant be negative.\n");
                }
            } else {
                trash = in.nextLine();
                System.out.println("You Put " + trash);
                System.out.println("You need a valid num");
            }
        } while (!done);
        double gallonsNeededFor100 = 100.0 / mpg;
        double costFor100Miles = gallonsNeededFor100 * PPG;
        double distanceFullTank = galls * mpg;
        System.out.printf("%nCost to drive 100 miles: $%.2f%n", costFor100Miles);
        System.out.printf("Distance you can drive with a full tank: %.2f miles%n", distanceFullTank);
        in.close();
    }
}