public class ConcreteObserver implements Observer{

    private Subject topic;
    protected int state = 0;

    @Override
    public void update() {
        this.state = topic.getUpdate();
    }

    public void printState() {
        System.out.println("Concrete Obserer: Actual state: "+state);
    }

    @Override
    public void setSubject(Subject s) {
        this.topic = s;
    }
}
