package gympacks;

import java.sql.Connection;

public class Testclass {

    public static void main(String[] args) 
    {

        try {
            Connection con = DBclass.getConnection();

            if (con != null) {
                System.out.println("TiDB Cloud Connected Successfully!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}