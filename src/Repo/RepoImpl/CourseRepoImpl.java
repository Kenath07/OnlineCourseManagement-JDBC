package Repo.RepoImpl;

import Repo.CourseRepo;
import onlinecoursemanagementsystem.Objects.Course;
import onlinecoursemanagementsystem.config.DbConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepoImpl implements CourseRepo {
    private static final DbConfig dbConfig = DbConfig.getInstance();

    @Override
    public void addCourse(Course course) {
        String sql = "INSERT INTO courses (code, name, duration, price, students) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConfig.dbConnction();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, course.getCode());
            ps.setString(2, course.getName());
            ps.setString(3, course.getDuration());
            ps.setDouble(4, course.getPrice());
            ps.setInt(5, course.getStudents());
            
            ps.executeUpdate();
        } catch (Exception ex) {
            System.err.println("Error adding course: " + ex.getMessage());
        }
    }

    @Override
    public Course findCourseByCode(String code) {
        String sql = "SELECT * FROM courses WHERE code = ?";
        
        try (Connection conn = dbConfig.dbConnction();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return new Course(
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getString("duration"),
                    rs.getDouble("price"),
                    rs.getInt("students")
                );
            }
        } catch (Exception ex) {
            System.err.println("Error finding course: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Course> findCoursesByName(String name) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE name LIKE ?";
        
        try (Connection conn = dbConfig.dbConnction();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                courses.add(new Course(
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getString("duration"),
                    rs.getDouble("price"),
                    rs.getInt("students")
                ));
            }
        } catch (Exception ex) {
            System.err.println("Error searching courses: " + ex.getMessage());
        }
        return courses;
    }

    @Override
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses ORDER BY name";
        
        try (Connection conn = dbConfig.dbConnction();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                courses.add(new Course(
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getString("duration"),
                    rs.getDouble("price"),
                    rs.getInt("students")
                ));
            }
        } catch (Exception ex) {
            System.err.println("Error retrieving courses: " + ex.getMessage());
        }
        return courses;
    }

    @Override
    public void updateCourseStudents(String code, int newCount) {
        String sql = "UPDATE courses SET students = ? WHERE code = ?";
        
        try (Connection conn = dbConfig.dbConnction();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, newCount);
            ps.setString(2, code);
            ps.executeUpdate();
        } catch (Exception ex) {
            System.err.println("Error updating course: " + ex.getMessage());
        }
    }
}