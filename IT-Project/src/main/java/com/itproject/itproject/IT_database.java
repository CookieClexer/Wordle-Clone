package com.itproject.itproject;

import java.sql.*;

public class IT_database
{
    private Connection conn = null;
    public void opendb()
    {

        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM users WHERE ID = 1";


        try
        {
            //Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(url);
            System.out.println("Opened database successfully");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next())
            {
                System.out.printf("DB output: %s\n", rs.getString("password"));
            }
        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
            //System.exit(0);
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }


    }

}
