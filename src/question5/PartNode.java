package question5;

import java.util.ArrayList;

public class PartNode {

    String partNumber;
    String partName;

    ArrayList<PartNode> childParts = new ArrayList<>();

    public PartNode(String partNumber, String partName) {

        this.partNumber = partNumber;
        this.partName = partName;

    }

    public void addChild(PartNode child) {

        childParts.add(child);

    }

    public void displayTree(String indent) {

        System.out.println(indent + partName);

        for (PartNode child : childParts) {

            child.displayTree(indent + "  ");

        }

    }

}
