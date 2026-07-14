package question1.model;

import java.util.ArrayList;

public class WTPart {

    private int partNumber;
    private String partName;
    private String revision;
    private String lifecycleState;

    // List to store documents
    ArrayList<WTDocument> documents = new ArrayList<>();

    // Constructor
    public WTPart(int partNumber, String partName,
                  String revision, String lifecycleState) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.revision = revision;
        this.lifecycleState = lifecycleState;
    }

    // Method to add document
    public void addDocument(WTDocument document) {

        documents.add(document);
    }

    // Display Part Details
    public void displayPart() {

        System.out.println("--------------------------------");
        System.out.println("Part Number      : " + partNumber);
        System.out.println("Part Name        : " + partName);
        System.out.println("Revision         : " + revision);
        System.out.println("Lifecycle State  : " + lifecycleState);

        System.out.println("\nAssociated Documents");

        for (WTDocument doc : documents) {

            System.out.println("---------------------");

            doc.displayDocument();
        }
    }
}