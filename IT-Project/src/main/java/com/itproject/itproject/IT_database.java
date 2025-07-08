package com.itproject.itproject;

import java.sql.*;

public class IT_database
{
    private Connection conn = null;

    public void opendb()
    {

        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM users WHERE ID = 2";

        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("Opened database successfully (startup test)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.printf("DB Connection: %s\n", rs.getString("username"));

        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (startup test)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public boolean checkData(String usn, String pwd)
    {
        boolean check = false;

        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM users WHERE username = '"+ usn +"'";

        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("Opened database successfully (Datacheck)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (pwd.equals(rs.getString("password")))
            {
                System.out.printf("Logged in successfully as %s\n", rs.getString("username"));
                check = true;

            }
            else
            {
                System.out.printf("Wrond Login-Data!\n");
                check = false;
            }

        } catch (SQLException e)
        {
            System.out.printf("Wrond Login-Data!\n");
            check = false;
            System.out.println(e.getMessage());

        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (Datacheck)\n");

                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return check;
    }

    public int searchUid(String usn)
    {
        int id = 0;
        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM users WHERE username = '"+ usn +"'";

        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("Opened database successfully (setUid)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            id = rs.getInt("id");

            System.out.printf("UID: %d\n", id);

        } catch (SQLException e)
        {
            System.out.println(e.getMessage());

            //System.exit(0);
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (setUid)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return id;
    }

}
