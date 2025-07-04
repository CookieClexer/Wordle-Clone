package com.itproject.itproject;

import java.sql.*;

public class IT_database
{
    private Connection conn = null;
    public void opendb()
    {

        String url = "jdbc:sqlite:com/itproject/itproject/IT.db";


        try
        {
            //Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection(url);
            System.out.println("Opened database successfully");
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
