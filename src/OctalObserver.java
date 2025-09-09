public class OctalObserver extends ConcreteObserver{

    @Override
    public void printState() {
        System.out.println("OctalObserver: Actual State= "+Integer.toOctalString(this.state));
    }
}
