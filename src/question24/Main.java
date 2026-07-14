package question24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Parent Assembly
        Part assembly = new Part(
                "P-1001",
                "Battery Assembly",
                "A",
                "RELEASED",
                "Assembly",
                "Admin",
                LocalDate.now());

        // Child Parts
        Part cell = new Part(
                "P-1002",
                "Battery Cell",
                "A",
                "RELEASED",
                "Component",
                "Admin",
                LocalDate.now());

        Part cover = new Part(
                "P-1003",
                "Battery Cover",
                "A",
                "RELEASED",
                "Component",
                "Admin",
                LocalDate.now());

        Part wiring = new Part(
                "P-1004",
                "Wiring Harness",
                "A",
                "RELEASED",
                "Component",
                "Admin",
                LocalDate.now());

        Part connector = new Part(
                "P-1005",
                "Connector",
                "A",
                "RELEASED",
                "Component",
                "Admin",
                LocalDate.now());

        Part bracket = new Part(
                "P-1006",
                "Mounting Bracket",
                "A",
                "RELEASED",
                "Component",
                "Admin",
                LocalDate.now());

        List<PartUsageLink> bom = new ArrayList<>();

        bom.add(new PartUsageLink(
                assembly,
                cell,
                12,
                "Each",
                10,
                100,
                "A1"));

        bom.add(new PartUsageLink(
                assembly,
                cover,
                1,
                "Each",
                20,
                200,
                "A2"));

        bom.add(new PartUsageLink(
                assembly,
                wiring,
                1,
                "Each",
                30,
                300,
                "A3"));

        bom.add(new PartUsageLink(
                wiring,
                connector,
                4,
                "Each",
                40,
                400,
                "A4"));

        bom.add(new PartUsageLink(
                assembly,
                bracket,
                2,
                "Each",
                50,
                500,
                "A5"));

        // Console Output

        System.out.println("Battery Assembly [P-1001, Rev A]");

        System.out.println("  ├── Battery Cell [P-1002, Rev A] Qty:12 Each");

        System.out.println("  ├── Battery Cover [P-1003, Rev A] Qty:1 Each");

        System.out.println("  ├── Wiring Harness [P-1004, Rev A] Qty:1 Each");

        System.out.println("  │      └── Connector [P-1005, Rev A] Qty:4 Each");

        System.out.println("  └── Mounting Bracket [P-1006, Rev A] Qty:2 Each");

        ExcelExporter.exportToExcel(bom);

    }

}