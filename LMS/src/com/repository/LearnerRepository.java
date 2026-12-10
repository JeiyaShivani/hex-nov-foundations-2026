package com.repository;

import com.dto.EnrolledCourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {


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
}
