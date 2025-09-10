package Observers;

public class Barista implements IObserver {
    
    private String name;
    private String id;
    
    
    public Barista(String name, String id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public void update(String message) {
        System.out.println("hey " + this.name + " new coffee batch available: " + message);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
