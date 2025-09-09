import java.util.ArrayList;

public class ConcreteSubject implements Subject <Integer>{

    private ArrayList<Observer> subscribers = new ArrayList<>();
    private int state = 0;

    public void postMessage(int s) {
        this.state = s;
        notificate();
    }

    @Override
    public void register(Observer o) {
        subscribers.add(o);
        o.setSubject(this);
    }

    @Override
    public void unregister(Observer o) {
        subscribers.remove(o);
        o.setSubject(null);
    }

    @Override
    public void notificate() {
        for (Observer o : subscribers) {
            o.update();
        }
    }

    @Override
    public int getUpdate() {
        return state;
    }
}
