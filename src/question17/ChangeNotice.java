package question17;

import java.util.ArrayList;

public class ChangeNotice {

    String changeNoticeNumber;

    ArrayList<Part> parts = new ArrayList<>();

    ArrayList<Document> documents = new ArrayList<>();

    public ChangeNotice(String changeNoticeNumber) {

        this.changeNoticeNumber = changeNoticeNumber;

    }

    public void addPart(Part part) {

        parts.add(part);

    }

    public void addDocument(Document document) {

        documents.add(document);

    }

    public void displaySummary() {

        int releasedCount = 0;
        int inWorkCount = 0;

        for (Part part : parts) {

            if (part.state.equals("RELEASED")) {

                releasedCount++;

            } else if (part.state.equals("INWORK")) {

                inWorkCount++;

            }

        }

        System.out.println("Change Notice : " + changeNoticeNumber);

        System.out.println("Affected Parts : " + parts.size());

        System.out.println("Affected Documents : " + documents.size());

        System.out.println("Released Parts : " + releasedCount);

        System.out.println("In Work Parts : " + inWorkCount);

    }

}