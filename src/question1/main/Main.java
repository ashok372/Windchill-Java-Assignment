package question1.main;

import question1.model.WTDocument;
import question1.model.WTPart;

public class Main {

    public static void main(String[] args) {

        // Create Documents

        WTDocument doc1 = new WTDocument(
                "DOC001",
                "Battery Drawing",
                "PDF",
                "A",
                "RELEASED");

        WTDocument doc2 = new WTDocument(
                "DOC002",
                "Battery Specification",
                "WORD",
                "A",
                "INWORK");

        WTDocument doc3 = new WTDocument(
                "DOC003",
                "Motor Drawing",
                "PDF",
                "B",
                "UNDER_REVIEW");

        WTDocument doc4 = new WTDocument(
                "DOC004",
                "Wheel Drawing",
                "PDF",
                "A",
                "RELEASED");


        // Create Parts

        WTPart part1 = new WTPart(
                1001,
                "Battery",
                "A",
                "INWORK");

        WTPart part2 = new WTPart(
                1002,
                "Motor",
                "B",
                "UNDER_REVIEW");

        WTPart part3 = new WTPart(
                1003,
                "Wheel",
                "A",
                "RELEASED");

        part1.addDocument(doc1);
        part1.addDocument(doc2);

        part2.addDocument(doc3);

        part3.addDocument(doc4);


        // Display Parts with Associated Documents

        part1.displayPart();

        part2.displayPart();

        part3.displayPart();

    }
}