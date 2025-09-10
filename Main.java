import java.util.Scanner;

import Observers.Barista;
import Producers.Producer;

public class Main {
    
    public static void main(String[] args) {
        Producer producer = new Producer();
        Scanner scanner = new Scanner(System.in);
        int condition = -1;
        while (condition != 0) {
            System.out.println("1. Add Barista");
            System.out.println("2. Remove Barista");
            System.out.println("3. Show Baristas");
            System.out.println("4. Produce Coffee Batch");
            System.out.println("0. Exit");
            condition = Integer.parseInt(scanner.nextLine());
            switch (condition) {
                case 1:
                    System.out.println("Enter Barista name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter Barista ID:");
                    String id = scanner.nextLine();
                    producer.registerObserver(new Barista(name, id));
                    break;
                case 2:
                    producer.removeMenu();
                    break;
                case 3:
                    producer.getObservers();
                    break;
                case 4:
                    producer.produceBatch();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
        scanner.close();
    }
}
