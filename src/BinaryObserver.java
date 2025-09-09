public class BinaryObserver extends ConcreteObserver{

    @Override
    public void printState() {
        System.out.println("BinaryObserver: Actual State= "+Integer.toBinaryString(this.state));
    }
}
