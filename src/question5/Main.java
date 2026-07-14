package question5;

public class Main {

    public static void main(String[] args) {

        PartNode car = new PartNode("P001", "Car");

        PartNode engine = new PartNode("P002", "Engine");
        PartNode piston = new PartNode("P003", "Piston");
        PartNode valve = new PartNode("P004", "Valve");

        PartNode wheelAssembly = new PartNode("P005", "Wheel Assembly");
        PartNode tyre = new PartNode("P006", "Tyre");
        PartNode rim = new PartNode("P007", "Rim");

        engine.addChild(piston);
        engine.addChild(valve);

        wheelAssembly.addChild(tyre);
        wheelAssembly.addChild(rim);

        car.addChild(engine);
        car.addChild(wheelAssembly);

        car.displayTree("");

    }

}