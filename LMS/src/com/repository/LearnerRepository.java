package com.repository;

import com.dto.EnrolledCourseDto;
import com.dto.ReviewDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public int getLearnerId(String username) {

        try(Connection con = DBConnection.dbConnect()) {

            String sql = """
                SELECT l.id
                FROM learner l
                JOIN user u ON l.user_id = u.id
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

    public List<EnrolledCourseDto> getEnrolledCourses(int learnerId) {
        List<EnrolledCourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()) {

//            String sql= """
//                    select c.name,c.fee,i.name from learner_course lc
//                     join course c on lc.course_id=c.id join instructor i
//                      on c.instructor_id= i.id where lc.learner_id=8
//                    """;
//                    -- hardcoded id but we have to get it..so we add a method to get the learner id and then pass it as parameter
//            IO.println("Received learner ID: " + learnerId);
            String sql = """
                    SELECT c.id, c.name, c.fee, i.name
                    FROM learner_course lc
                    JOIN course c ON lc.course_id = c.id
                    JOIN instructor i ON c.instructor_id = i.id
                    WHERE lc.learner_id = ?
                    """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, learnerId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                EnrolledCourseDto dto = new EnrolledCourseDto(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                );

                list.add(dto);
            }

        }
        catch(SQLException e){
            IO.println("Operation denied.");
//            e.printStackTrace();
        }
        return list;


    }

    public void enrollLearner(int learnerId, int courseId, double amt, String coupon) {
        try(Connection con = DBConnection.dbConnect()){

            String sql="{ CALL enroll(?,?,?,?)}";
            CallableStatement callableStatement = con.prepareCall(sql);
            //step 3:give values of parameters ?,?,?
            callableStatement.setInt(1, learnerId);
            callableStatement.setInt(2, courseId);
            callableStatement.setDouble(3, amt);
            callableStatement.setString(4,coupon);
            callableStatement.execute();



        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateProfile(int learnerId, String name, String email,
                              String phone, String password) {
        String sql = """
            update learner
            set name = ?, email = ?, phone = ?, password = ?
            where id = ?
            """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, password);
            ps.setInt(5, learnerId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                IO.println("Profile updated.");
            } else {
                throw new RuntimeException("Learner not found.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<ReviewDto> viewReviews(int productId) {

        List<ReviewDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
           String sql= """
                   select * from review3 where product_id=?
                   """;

           PreparedStatement ps=con.prepareStatement(sql);
           ps.setInt(1,productId);
           ResultSet rs=ps.executeQuery();

            while(rs.next()) {

                ReviewDto dto = new ReviewDto(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getString(3)
                );

                list.add(dto);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}
