package onlinecoursemanagementsystem.Util;

import Repo.CourseRepo;
import Repo.RepoImpl.CourseRepoImpl;
import onlinecoursemanagementsystem.Objects.Course;
import java.sql.SQLException;
import java.util.List;

public class CourseCodeGenerator {
    private final CourseRepo courseRepo = new CourseRepoImpl();

    public String generateCourseCode() throws SQLException {
        String lastCode = getLastCourseCode();
        
        if (lastCode == null) {
            return "NEX001";
        } else {
            try {
                int num = Integer.parseInt(lastCode.substring(3)) + 1;
                return String.format("NEX%03d", num);
            } catch (NumberFormatException e) {
                return "NEX001";
            }
        }
    }

    private String getLastCourseCode() throws SQLException {
        try {
            List<Course> allCourses = courseRepo.getAllCourses();
            if (allCourses.isEmpty()) {
                return null;
            }
            
            return allCourses.stream()
                .map(Course::getCode)
                .filter(code -> code.startsWith("NEX"))
                .max(String::compareTo)
                .orElse(null);
                
        } catch (Exception e) {
            throw new SQLException("Error generating course code: " + e.getMessage());
        }
    }
}