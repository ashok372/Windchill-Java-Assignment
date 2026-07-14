package question17;

public class Main {

    public static void main(String[] args) {

        Part part1 = new Part("Battery", "RELEASED");
        Part part2 = new Part("Motor", "INWORK");
        Part part3 = new Part("Wheel", "INWORK");

        Document doc1 = new Document("Battery Drawing");
        Document doc2 = new Document("Motor Specification");


        ChangeNotice cn = new ChangeNotice("CN-001");

        cn.addPart(part1);
        cn.addPart(part2);
        cn.addPart(part3);

        cn.addDocument(doc1);
        cn.addDocument(doc2);

        cn.displaySummary();

    }

}
