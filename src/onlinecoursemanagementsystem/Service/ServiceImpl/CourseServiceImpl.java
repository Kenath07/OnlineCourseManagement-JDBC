package onlinecoursemanagementsystem.Service.ServiceImpl;

import onlinecoursemanagementsystem.Service.CourseService;
import onlinecoursemanagementsystem.Objects.Course;
import Repo.CourseRepo;
import Repo.RepoImpl.CourseRepoImpl;
import java.util.List;
import java.util.Scanner;

public class CourseServiceImpl implements CourseService {
    private final CourseRepo courseRepo = new CourseRepoImpl();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void addNewCourse() {
        System.out.println();
        System.out.println("--- Add New Course ---");
        
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter course duration: ");
        String duration = scanner.nextLine();
        
        System.out.print("Enter course price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); 
        
        String code = generateCourseCode();
        
        Course course = new Course(code, name, duration, price, 0);
        courseRepo.addCourse(course);
        
        System.out.println();
        System.out.println("Course added successfully!");
        System.out.println("Generated Course Code: " + code);
    }

    @Override
    public void joinCourse() {
        System.out.println();
        System.out.println("--- Join a Course ---");
        System.out.print("Enter course code or name to search: ");
        String searchTerm = scanner.nextLine();
        
        List<Course> courses = searchCourses(searchTerm);
        
        if (courses.isEmpty()) {
            System.out.println("No courses found matching your search.");
            return;
        }
        
        displayCoursesTable(courses);
        
        System.out.println();
        System.out.print("Enter course code to join (or 'back' to return): ");
        String courseCode = scanner.nextLine();
        
        if (courseCode.equalsIgnoreCase("back")) {
            return;
        }
        
        Course selectedCourse = courseRepo.findCourseByCode(courseCode);
        
        if (selectedCourse == null) {
            System.out.println("Invalid course code.");
            return;
        }
        
        System.out.println();
        System.out.println("--- Course Details ---");
        System.out.println(selectedCourse.toString());
        
        System.out.println();
        System.out.print("1. Join this course");
        System.out.println("2. Back to menu");
        System.out.println("3. Enter choice:");
        System.out.println();
        int joinChoice = scanner.nextInt();
        scanner.nextLine();
        
        if (joinChoice == 1) {
            int newCount = selectedCourse.getStudents() + 1;
            courseRepo.updateCourseStudents(courseCode, newCount);
            System.out.println();
            System.out.println("Successfully joined the course!");
        }
    }

    @Override
    public void viewCourseList() {
        System.out.println();
        System.out.println("--- Course List ---");
        List<Course> courses = courseRepo.getAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        
        displayCoursesTable(courses);
        
        System.out.println();
        System.out.print("Enter course code to view details (or 'back' to return): ");
        String courseCode = scanner.nextLine();
        
        if (courseCode.equalsIgnoreCase("back")) {
            return;
        }
        
        Course selectedCourse = courseRepo.findCourseByCode(courseCode);
        
        if (selectedCourse != null) {
            System.out.println();
            System.out.println("--- Course Details ---");
            System.out.println(selectedCourse.toString());
        } else {
            System.out.println("Course not found!");
        }
        
        System.out.println();
        System.out.println("Press enter to return to main menu...");
        scanner.nextLine();
    }

    private List<Course> searchCourses(String searchTerm) {
        Course course = courseRepo.findCourseByCode(searchTerm);
        if (course != null) {
            return List.of(course);
        }
        return courseRepo.findCoursesByName(searchTerm);
    }

    private void displayCoursesTable(List<Course> courses) {
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-12s %-10s %-8s\n", 
            "Code", "Name", "Duration", "Price", "Students");
        System.out.println("---------------------------------------------------------------");
        
        for (Course course : courses) {
            System.out.printf("%-10s %-25s %-12s $%-9.2f %-8d\n",
                course.getCode(),
                course.getName(),
                course.getDuration(),
                course.getPrice(),
                course.getStudents());
        }
        
        System.out.println("---------------------------------------------------------------");
    }

    private String generateCourseCode() {
        List<Course> allCourses = courseRepo.getAllCourses();
        if (allCourses.isEmpty()) {
            return "NEX001";
        }
        
        String lastCode = allCourses.stream()
            .map(Course::getCode)
            .filter(code -> code.startsWith("NEX"))
            .max(String::compareTo)
            .orElse("NEX000");
        
        try {
            String numericPart = lastCode.substring(3);
            int nextNum = Integer.parseInt(numericPart) + 1;
            return String.format("NEX%03d", nextNum);
        } catch (NumberFormatException e) {
            return "NEX001";
        }
    }
}