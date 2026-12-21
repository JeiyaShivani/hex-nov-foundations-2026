package com.repository;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;
import com.utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {
    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.id as instructor_id,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getInt("instructor_id"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")

                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
        }
        return list;
    }

    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN address a ON l.address_id = a.id;  
                    """;
//            here using left join bcz address can be null so if we use join it wont work..left join means even if null it will be handled
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
//            e.printStackTrace();

        }
        return list;
    }

    public List<InstructorDto> getInstructorInfo() {

        List<InstructorDto> list=new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    select i.id as id,
                    i.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from instructor i
                    left join user u ON i.user_id = i.id
                    left join  contact c ON i.contact_id = c.id
                   left join  address a ON i.address_id = a.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
               InstructorDto dto = new InstructorDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }


        }
        catch (SQLException e){
            System.out.println("Operation denied");
            //e.printStackTrace();
        }
        return list;
    }

    public void instructorSignUp(Instructor instructor) {
        Connection con = null;

        try {
            con = DBConnection.dbConnect();
            String sql = """
                INSERT INTO users(username, password, role, is_active)
                VALUES (?, ?, ?, ?)
                """;

            long userId;

            try (PreparedStatement pstmt =
                         con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                User user = instructor.getUser();

                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getPassword());
                pstmt.setString(3, user.getRole().toString());
                pstmt.setBoolean(4, user.isActive());

                pstmt.executeUpdate();

                try (ResultSet rst = pstmt.getGeneratedKeys()) {
                    if (!rst.next()) {
                        throw new SQLException("User ID not generated");
                    }
                    userId = rst.getLong(1);
                }
            }
            // STEP 2: Insert contact
            sql = """
                INSERT INTO contact(main_phone, main_email)
                VALUES (?, ?)
                """;

            long contactId;

            try (PreparedStatement pstmt =
                         con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                Contact contact = instructor.getContact();

                pstmt.setString(1, contact.getPrimaryContact());
                pstmt.setString(2, contact.getPrimaryEmail());

                pstmt.executeUpdate();

                try (ResultSet rst = pstmt.getGeneratedKeys()) {
                    if (!rst.next()) {
                        throw new SQLException("Contact ID not generated");
                    }
                    contactId = rst.getLong(1);
                }
            }


            // STEP 3: Insert instructor
            sql = """
                INSERT INTO instructor(name, salary, user_id, contact_id)
                VALUES (?, ?, ?, ?)
                """;

            try (PreparedStatement pstmt = con.prepareStatement(sql)) {

                pstmt.setString(1, instructor.getName());
                pstmt.setDouble(2, instructor.getSalary());
                pstmt.setLong(3, userId);
                pstmt.setLong(4, contactId);

                pstmt.executeUpdate();
            }


            // STEP 4: Commit
            con.commit();

            System.out.println("Instructor onboarded successfully!");

        }
        catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
            }

            throw new RuntimeException("Instructor onboarding failed", e);
        }
        finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public List<CourseInstructorStatDto> getCourseInstructorStat()  {
        List<CourseInstructorStatDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select i.name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    group by i.name
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                CourseInstructorStatDto dto = new CourseInstructorStatDto(
                        rst.getString("name"),
                        rst.getInt("num_of_courses")
                );
                list.add(dto);
            }

        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return list;
    }
}