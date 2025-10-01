package observer;

public class Dashboard implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[DASHBOARD] " + message);
    }
}
