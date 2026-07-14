package question11;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Part> parts = new ArrayList<>();

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:sqlserver://LAPTOP-SMOQ98DA;databaseName=Windchill;encrypt=true;trustServerCertificate=true",
                    "sa",
                    "Admin@123"
            );

            String sql = "SELECT * FROM WT_PART";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Part part = new Part(

                        rs.getString("partNumber"),
                        rs.getString("partName"),
                        rs.getString("state")

                );

                parts.add(part);

            }

            for (Part part : parts) {
                part.displayPart();
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}