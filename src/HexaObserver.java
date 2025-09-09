public class HexaObserver extends ConcreteObserver{

    @Override
    public void printState() {
        System.out.println("HexaObserver: Actual State= "+Integer.toHexString(this.state));
    }
}
