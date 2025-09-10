package Producers;

public interface ISubject {
    void registerObserver(Observers.IObserver observer);
    void removeObserver(Observers.IObserver observer);
    void notifyObservers(String message);
}
