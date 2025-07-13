package com.itproject.itproject;

import java.sql.*;
import java.util.Objects;

public class IT_database
{
    private Connection conn = null;
    private String url = "jdbc:sqlite:" + Objects.requireNonNull(IT_main.MainScene.class.getResource("IT.db")) ; // old = ../IT-Project/IT-Project/src/main/resources/com/itproject/itproject/IT.db

    public void opendb()
    {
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

    public void registerAccount(String username, String password)
    {
        String sqlCreateUser = "INSERT INTO users (username, password)\n" +
                    "VALUES ('"+ username +"', '"+ password +"');";


        try
        {
            conn = DriverManager.getConnection(url);


            Statement stmtCreate = conn.createStatement();


            stmtCreate.executeQuery(sqlCreateUser);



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

    private boolean secureReg(String username)
    {
        boolean secure = false;
        String sql = "SELECT * FROM users WHERE username = '"+ username +"'";

        try {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (secureReg)");


            Statement stmt = conn.createStatement();


            ResultSet rs = stmt.executeQuery(sql);

            System.out.printf("[secureReg-CheckData] Id: %d | username: %s\n", rs.getInt("id"), rs.getString("username"));


            if (rs.getInt("id") != 0) {
                System.out.printf("[secureReg] There is already an user by this name!\n");
                secure = false;
            }

            if (rs.getInt("id") == 0)
            {
                System.out.printf("[secureReg] No existing user found\n");
                secure = true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (secureReg)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return secure;

    }


    public boolean registration (String username, String password)
    {
        boolean regStatus = false;

        String sqlCheck = "SELECT * FROM users WHERE username = '" + username + "'";

        if (secureReg(username)) {
            registerAccount(username, password);

            try {
                conn = DriverManager.getConnection(url);
                System.out.println("\nOpened database successfully (Registration)");


                Statement stmt = conn.createStatement();


                ResultSet rs = stmt.executeQuery(sqlCheck);

                System.out.printf("[New User] Id: %d | username: %s\n", rs.getInt("id"), rs.getString("username"));


                if (rs.getInt("id") == 0) {
                    System.out.printf("Registration Failed! (Database created user)\n");
                }
                {
                    System.out.printf("Registration was Successfully! (Database created user)\n");
                    regStatus = true;
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            } finally {
                try {
                    if (conn != null) {
                        conn.close();
                        System.out.println("Closed database successfully (Registration)\n");
                    }
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }

        return regStatus;

    }

    public int searchUid(String usn)
    {
        int id = 0;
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

    public void setStats(int uID, int statType, double value) //statType 0 = games; statType 1 = wins; statType 2 = averageguesses;
    {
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
                                                        "SET games = "+ value + " WHERE uid = " + uID);
                    System.out.printf("New Games: %s\n", rs.getString("games"));
                    break;
                case 1: //grab wins;
                    stmt.executeQuery("UPDATE stats "+
                            "SET wins = "+ value + " WHERE uid = " + uID);
                    System.out.printf("New Wins: %s\n", rs.getString("wins"));
                    break;
                case 2: // grab average guesses
                    stmt.executeQuery("UPDATE stats "+
                            "SET aguesses = "+ value + " WHERE uid = " + uID);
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
