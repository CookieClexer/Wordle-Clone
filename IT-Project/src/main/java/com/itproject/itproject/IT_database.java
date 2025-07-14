package com.itproject.itproject;

import java.sql.*;
import java.util.Objects;

public class IT_database // Class for all database related methods
{
    private Connection conn = null;
    private final String url = "jdbc:sqlite:" + Objects.requireNonNull(IT_main.MainScene.class.getResource("IT.db")) ; // Location of Database (Needs to be changed if database files is moved!)

    public void opendb() // Method to check whether database is found and connected
    {
        String sql = "SELECT * FROM users WHERE ID = 2";

        try
        {
            conn = DriverManager.getConnection(url); // Open connection to database
            System.out.println("\nOpened database successfully (Connection test)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql); // Searching user by user-ID 2 in database, to check if this is possible

            System.out.printf("DB Connection: %s\n", rs.getString("username"));


        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close(); // Close connection to database
                    System.out.println("Closed database successfully (Connection test)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public boolean checkData(String usn, String pwd) // Method to verify the login information provided by the user
    {
        boolean check;
        String sql = "SELECT * FROM users WHERE username = '"+ usn +"'"; // Username to find the correct account

        try
        {
            conn = DriverManager.getConnection(url); // Open connection to database
            System.out.println("\nOpened database successfully (Datacheck)");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (pwd.equals(rs.getString("password"))) // Check if password matches the one form the provided username
            {
                System.out.printf("Logged in successfully as %s\n", rs.getString("username"));
                check = true;

            }
            else // If the password or username provided, are incorrect
            {
                System.out.print("Wrong Login-Data!\n");
                check = false;
            }

        } catch (SQLException e) // If there is any database connection problem, blocking login request
        {
            System.out. print("Wrong Login-Data!\n");
            check = false;
            System.out.println(e.getMessage());

        } finally
        {
            try {
                if (conn != null) {
                    conn.close(); // Close connection to database
                    System.out.println("Closed database successfully (Datacheck)\n");

                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return check;
    }

    private void registerAccount(String username, String password) // Method for the account registration
    {
        String sqlCreateUser = "INSERT INTO users (username, password)\n" +
                    "VALUES ('"+ username +"', '"+ password +"');"; // Database call to create new entry with username and password


        try
        {
            conn = DriverManager.getConnection(url); // Open connection to database

            Statement stmtCreate = conn.createStatement();

            stmtCreate.executeQuery(sqlCreateUser);



        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close(); // Close connection to database
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }


    }

    private boolean secureReg(String username) // Method to check if there is already a user existing by the inputted name
    {
        boolean secure = false;
        String sql = "SELECT * FROM users WHERE username = '"+ username +"'";

        try {
            conn = DriverManager.getConnection(url); // Open connection to database
            System.out.println("\nOpened database successfully (secureReg)");


            Statement stmt = conn.createStatement();


            ResultSet rs = stmt.executeQuery(sql);

            System.out.printf("[secureReg-CheckData] Id: %d | username: %s\n", rs.getInt("id"), rs.getString("username"));


            if (rs.getInt("id") != 0) {
                System.out.print("[secureReg] There is already an user by this name!\n");
            }

            if (rs.getInt("id") == 0)
            {
                System.out.print("[secureReg] No existing user found\n");
                secure = true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close(); // Close connection to database
                    System.out.println("Closed database successfully (secureReg)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return secure;

    }


    public boolean registration (String username, String password) // Method to create a new user account
    {
        boolean regStatus = false;

        String sqlCheck = "SELECT * FROM users WHERE username = '" + username + "'";

        if (secureReg(username)) { // Check if there is already a user by this name
            registerAccount(username, password); // Create new user with inputted username and password

            try {
                conn = DriverManager.getConnection(url); // Open connection to database
                System.out.println("\nOpened database successfully (Registration)");


                Statement stmt = conn.createStatement();


                ResultSet rs = stmt.executeQuery(sqlCheck);
                int uID = rs.getInt("id");

                System.out.printf("[New User] Id: %d | username: %s\n", rs.getInt("id"), rs.getString("username"));




                if (rs.getInt("id") == 0) { // Check if there was a new id created for the user (If this is false, the registration did not work
                    System.out.print("Registration Failed! (Database created user)\n");
                }
                {
                    System.out.print("Registration was Successfully! (Database created user)\n");
                    regStatus = true;
                }

                conn.close();
                createStats(uID);



            } catch (SQLException e) {
                System.out.println(e.getMessage());
            } finally {
                try {
                    if (conn != null) {
                        conn.close(); // Close connection to database
                        System.out.println("Closed database successfully (Registration)\n");
                    }
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }

        return regStatus;

    }

    public int searchUid(String usn) // Method to search the userID from the username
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

    private void createStats(int uID) // Method to create a new db entry for Stats
    {
        try
        {
            conn = DriverManager.getConnection(url);
            System.out.println("\nOpened database successfully (create stats)");



            Statement stmt = conn.createStatement();

            stmt.executeQuery("INSERT INTO stats (uid, wins, aguesses, games)\n" +
                        "VALUES ('"+ uID +"', '0', '0', '0');");





        } catch (SQLException e)
        {
            System.out.println(e.getMessage());
        } finally
        {
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Closed database successfully (create stats)\n");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public String getStats(int uID, int statType) //statType 0 = gamesplayed; statType 1 = wins; statType 2 = averageguesses; // Method to get all stats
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

                conn.close();
                createStats(uID);

                conn = DriverManager.getConnection(url);

                System.out.println("\nOpened database successfully (grab stats)");



                stmt = conn.createStatement();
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
                    System.out.print("Returning 0 cuz no entry\n");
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

    public void setStats(int uID, int statType, double value) //statType 0 = games; statType 1 = wins; statType 2 = averageguesses; // Method to set stats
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
                conn.close();
                createStats(uID);

                conn = DriverManager.getConnection(url);

                System.out.println("\nOpened database successfully (set stats)");



                stmt = conn.createStatement();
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
                    System.out.print("Invalid statype\n");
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
