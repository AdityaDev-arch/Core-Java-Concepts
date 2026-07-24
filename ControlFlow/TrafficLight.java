import java.util.*;
public class TrafficLight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the traffic light color:");
        String color = sc.nextLine().toLowerCase();
        switch (color)
        {
            case "red":
                System.out.println("Stop");
                break;
            case "yellow":
                System.out.println("Prepare to stop");
                break;
            case "green":
                System.out.println("Go");
                break;
            default:
                System.out.println("Invalid color");
        }
    sc.close();
    }
}
