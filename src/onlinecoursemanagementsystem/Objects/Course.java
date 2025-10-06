package onlinecoursemanagementsystem.Objects;

public class Course {
    private String code;
    private String name;
    private String duration;
    private double price;
    private int students;

    public Course(String code, String name, String duration, double price, int students) {
        this.code = code;
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.students = students;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDuration() { return duration; }
    public double getPrice() { return price; }
    public int getStudents() { return students; }
    
    // Setters
    public void setStudents(int students) { this.students = students; }

    @Override
    public String toString() {
        return "Course Code: " + code + "\n" +
               "Name: " + name + "\n" +
               "Duration: " + duration + "\n" +
               "Price: $" + price + "\n" +
               "Students: " + students;
    }
}