package TrafficLightInput;
import java.util.Scanner;

class TrafficLightInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Traffic Light Simulator ===");
        System.out.print("Enter traffic light color (red/yellow/green): ");
        String color = sc.nextLine().toLowerCase();  // user input

        if (color.equals("red")) {
            System.out.println("STOP!");
        } else if (color.equals("yellow")) {
            System.out.println("WAIT!");
        } else if (color.equals("green")) {
            System.out.println("GO!");
        } else {
            System.out.println("Invalid color!");
        }

        switch (color) {
            case "red":
                System.out.println("Traffic light is RED.");
                break;
            case "yellow":
                System.out.println("Traffic light is YELLOW.");
                break;
            case "green":
                System.out.println("Traffic light is GREEN.");
                break;
            default:
                System.out.println("Unknown traffic light color.");
        }

        sc.close();
    }
}
