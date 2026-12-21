package com.repository;

import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InstructorRepository {

    public int getInstructorId(String username) {
        try(Connection con = DBConnection.dbConnect()){

            String sql = """
                SELECT i.id
                FROM instructor i
                JOIN user u ON i.user_id = u.id
                WHERE u.username = ?
                """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                return rs.getInt(1);
            }

        }
        catch(SQLException e) {
            e.printStackTrace();
        }

        return -1;


    }

    public void updateDetails(String email, String contact,int instructorId) {

        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    update contact c
                    join instructor i on c.id=i.contact_id
                    set c.primary_contact=? , c.main_email=? 
                    where i.id = ?
                    """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,contact);
            ps.setString(2,email);
            ps.setInt(3, instructorId);
           int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Contact details updated successfully");
            } else {
                System.out.println("No matching instructor found");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
