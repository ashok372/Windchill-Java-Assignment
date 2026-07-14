package question1.model;

public class WTDocument {

    // Variables (Attributes)
    private String documentNumber;
    private String documentName;
    private String documentType;
    private String revision;
    private String lifecycleState;

    // Constructor
    public WTDocument(String documentNumber,
                      String documentName,
                      String documentType,
                      String revision,
                      String lifecycleState) {

        this.documentNumber = documentNumber;
        this.documentName = documentName;
        this.documentType = documentType;
        this.revision = revision;
        this.lifecycleState = lifecycleState;
    }

    // Method to display document details
    public void displayDocument() {

        System.out.println("Document Number : " + documentNumber);
        System.out.println("Document Name   : " + documentName);
        System.out.println("Document Type   : " + documentType);
        System.out.println("Revision        : " + revision);
        System.out.println("Lifecycle State : " + lifecycleState);
    }
}