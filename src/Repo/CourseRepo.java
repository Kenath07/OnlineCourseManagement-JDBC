package Repo;

import onlinecoursemanagementsystem.Objects.Course;
import java.util.List;

public interface CourseRepo {
    public abstract void addCourse(Course course);
    public abstract Course findCourseByCode(String code);
    public abstract List<Course> findCoursesByName(String name);
    public abstract List<Course> getAllCourses();
    public abstract void updateCourseStudents(String code, int newCount);
}