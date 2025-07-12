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
            System.out.println("\nOpened database successfully (startup test)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.printf("DB Connection: %s\n", rs.getString("username"));

            // add info if db not connected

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
            System.out.println("\nOpened database successfully (Datacheck)");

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

    public boolean registerAccount(String username, String password)
    {
        boolean regStatus = false;

        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sqlCreate = "INSERT INTO users (username, password)\n" +
                    "VALUES ('"+ username +"', '"+ password +"');";
        String sqlCheck = "SELECT * FROM stats WHERE username = " + username;


        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (registration)");


            Statement stmtCreate = conn.createStatement();
            Statement stmtCheck = conn.createStatement();

            stmtCreate.executeQuery(sqlCreate);

            ResultSet rs = stmtCheck.executeQuery(sqlCheck);


                System.out.printf("Registration was Successfully! (Database created user)\n");
                regStatus = true;

        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (registration)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }


        return regStatus;
    }

    public int searchUid(String usn)
    {
        int id = 0;
        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM users WHERE username = '"+ usn +"'";

        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (setUid)");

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

    public String getStats(int uID, int statType) //statType 0 = gamesplayed; statType 1 = wins; statType 2 = averageguesses;
    {
        String statValue = "";

        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM stats WHERE uid = "+ uID;


        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (grab stats)");



            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.getInt("sid") == 0)
            {

                ResultSet mkNew = stmt.executeQuery("INSERT INTO stats (uid, wins, aguesses, games)\n" +
                                                    "VALUES ('"+ uID +"', '0', '0', '0');");
                rs = stmt.executeQuery(sql);
            }




            System.out.printf("StatID: %d | UID: %d | Games: %s | Wins: %s | Average guesses: %s\n", rs.getInt("sid"), uID, rs.getString("games"), rs.getString("wins"), rs.getString("aguesses"));

            switch (statType)
            {
                case 0: //grab games;
                    statValue = rs.getString("games");
                    System.out.printf("Returning Games: %s\n", rs.getString("games"));
                    break;
                case 1: //grab wins;
                    statValue = rs.getString("wins");
                    System.out.printf("Returning Wins: %s\n", rs.getString("wins"));
                    break;
                case 2: // grab average guesses
                    statValue = rs.getString("aguesses");
                    System.out.printf("Returning average guesses: %s\n", rs.getString("aguesses"));
                    break;
                default:
                    statValue = "0";
                    System.out.printf("Returning 0 cuz no entry\n");
                    break;
            }



            // add info if db not connected

        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (grab stats)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return statValue;
    }

    public void setStats(int uID, int statType, int value) //statType 0 = games; statType 1 = wins; statType 2 = averageguesses;
    {
        String url = "jdbc:sqlite:../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db";
        String sql = "SELECT * FROM stats WHERE uid = "+ uID;


        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (set stats)");



            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.getInt("sid") == 0)
            {

                ResultSet mkNew = stmt.executeQuery("INSERT INTO stats (uid, wins, aguesses, games)\n" +
                        "VALUES ('"+ uID +"', '0', '0', '0');");
                rs = stmt.executeQuery(sql);
            }




            System.out.printf("StatID: %d | UID: %d | Games: %s | Wins: %s | Average guesses: %s\n", rs.getInt("sid"), uID, rs.getString("games"), rs.getString("wins"), rs.getString("aguesses"));


            switch (statType)
            {
                case 0: //grab games;
                    stmt.executeQuery("UPDATE stats "+
                                                        "SET games = games + "+ value + " WHERE uid = " + uID);
                    System.out.printf("New Games: %s\n", rs.getString("games"));
                    break;
                case 1: //grab wins;
                    stmt.executeQuery("UPDATE stats "+
                            "SET wins = wins + "+ value + " WHERE uid = " + uID);
                    System.out.printf("New Wins: %s\n", rs.getString("wins"));
                    break;
                case 2: // grab average guesses
                    stmt.executeQuery("UPDATE stats "+
                            "SET aguesses = aguesses + "+ value + " WHERE uid = " + uID);
                    System.out.printf("New average guesses: %s\n", rs.getString("aguesses"));
                    break;
                default:
                    System.out.printf("Invalid statype\n");
                    break;
            }

            // add info if db not connected

        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (set stats)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

    }


}
