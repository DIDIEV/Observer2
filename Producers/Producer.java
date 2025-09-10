package Producers;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Producer  implements ISubject{
    private List<Observers.IObserver> observers;
    private List<CoffeeBatch> coffeeBatches;
    private Scanner scanner = new Scanner(System.in);

    public Producer() {
        observers = new ArrayList<>();
        coffeeBatches = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observers.IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observers.IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observers.IObserver observer : observers) {
            observer.update(message);
            System.out.println("Notified " + ((Observers.Barista)observer).getName());
        }
    }

    public void getObservers() {
        for(Observers.IObserver observer : observers) {
            System.out.println("Barista: " + ((Observers.Barista)observer).getName());
        }
    }

    public void removeMenu() {
        System.out.println("Enter Barista name to remove:");
        String name = scanner.nextLine();
        Observers.IObserver toRemove = null;
        for (Observers.IObserver observer : observers) {
            if (((Observers.Barista)observer).getName().equals(name)) {
                toRemove = observer;
                break;
            }
        }
        if (toRemove != null) {
            removeObserver(toRemove);
            System.out.println("Removed Barista: " + name);
        } else {
            System.out.println("Barista not found: " + name);
        }
    }

    public void produceBatch() {

        System.out.println("Enter coffee type:");
        String coffeeType = scanner.nextLine();
        System.out.println("Enter coffee notes:");
        String coffeeNotes = scanner.nextLine();
        System.out.println("Enter coffee production place:");
        String coffeeProductionPlace = scanner.nextLine();
        System.out.println("Enter coffee height:");
        long coffeeHeight = scanner.nextLong();
        scanner.nextLine();  // Consume newline
        System.out.println("Enter coffee name:");
        String coffeeName = scanner.nextLine();

        CoffeeBatch batch = new CoffeeBatch(coffeeType, coffeeNotes, coffeeProductionPlace, coffeeHeight, coffeeName);
        coffeeBatches.add(batch);
        notifyObservers(batch.toString());
    }
}
