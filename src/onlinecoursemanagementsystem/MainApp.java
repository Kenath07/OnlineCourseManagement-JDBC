package onlinecoursemanagementsystem;

import onlinecoursemanagementsystem.Service.CourseService;
import onlinecoursemanagementsystem.Service.ServiceImpl.CourseServiceImpl;
import onlinecoursemanagementsystem.Util.SmsDisplay;
import java.util.Scanner;

public class MainApp {
    private static final CourseService courseService = new CourseServiceImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            SmsDisplay.display();
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choice) {
                case 1:
                    courseService.addNewCourse();
                    break;
                case 2:
                    courseService.joinCourse();
                    break;
                case 3:
                    courseService.viewCourseList();
                    break;
                case 4:
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println("\nPress enter to continue...");
            scanner.nextLine();
        }
    }
}