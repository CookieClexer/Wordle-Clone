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
            System.out.println("Opened database  test successfully");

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
            System.out.println("Opened database successfully");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

                System.out.printf("Login: %s\n", usn);

                if (pwd.equals(rs.getString("password")))
                {
                    check = true;
                    System.out.printf("Login success: %s\n", pwd);
                }
                else
                {
                    System.out.printf("Wrond Data!\n");
                    check = false;
                }

        } catch (SQLException e)
        {
            System.out.printf("Wrond Data!\n");
            check = false;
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
            System.out.println("Opened database successfully (setting uid)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            id = rs.getInt("id");

            System.out.printf("Set UID: %d\n", id);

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

        return id;
    }

}
