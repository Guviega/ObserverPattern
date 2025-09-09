//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Client c = new Client();
        BinaryObserver bo = new BinaryObserver();
        HexaObserver ho = new HexaObserver();
        OctalObserver oo = new OctalObserver();

        c.register(bo);
        c.register(ho);
        c.register(oo);

        bo.printState();
        ho.printState();
        oo.printState();

        c.postMessage(404);
        bo.printState();
        ho.printState();
        oo.printState();

        c.postMessage(202);
        bo.printState();
        ho.printState();
        oo.printState();

        c.postMessage(303);
        bo.printState();
        ho.printState();
        oo.printState();

    }
}