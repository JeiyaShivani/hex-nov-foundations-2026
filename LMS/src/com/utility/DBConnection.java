package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    //this is created inorder to be able to close the connection
    static Connection con;
    public static Connection dbConnect() {
        try {
            //step1: loading the driver
            Class.forName("com.mysql.cj.jdbc.Driver");//this statement alone can produce error
            IO.println("Driver loaded.");
        }
        catch (ClassNotFoundException e){
            IO.println("Driver issue"+e.getMessage());
        }

        //step2: establish the connection
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms_db_nov_2026","root","123456789");
            IO.println("Connection established at location: "+con);
        }
        catch (Exception e){
            IO.println("Connection issue"+ e.getMessage());
        }
        return con;
    }

    public static void dbClose(){
        try {
            if (!con.isClosed()) {
                con.close();
                IO.println("Db Connection closed.");
            }
        }
        catch (SQLException e){
            IO.println("DB close issue"+e.getMessage());
        }

    }

    //just to test the above,make the above methods static to test
    void main(){
        DBConnection.dbConnect();
        DBConnection.dbClose();
    }
}


/* ERROR I GOT:
Driver loaded.
Connection established at location: null
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.sql.Connection.isClosed()" because "com.utility.DBConnection.con" is null
	at com.utility.DBConnection.dbClose(DBConnection.java:34)
	at com.utility.DBConnection.main(DBConnection.java:48)
-- reason
DriverManager.getConnection(...) returns a Connection object—it does not assign con automatically. Because of this, con stays null, printing
Connection established at location: null and later throwing a NullPointerException when dbClose() calls con.isClosed().
 */