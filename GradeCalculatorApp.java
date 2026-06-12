import java.util.*;
class Student {
    private String name;
    private List<Double> marks;
    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }
    public void addMark(double mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        marks.add(mark);
    }
    public double getTotalMarks() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }
    public double getAveragePercentage() {
        if (marks.isEmpty()) {
            return 0;
        }
        return getTotalMarks() / marks.size();
    }
    public String getGrade() {
        double average = getAveragePercentage();
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
    public void displayReport() {
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Student Name      : " + name);
        System.out.println("Number of Subjects: " + marks.size());
        System.out.printf("Total Marks       : %.2f%n", getTotalMarks());
        System.out.printf("Average Percentage: %.2f%%%n", getAveragePercentage());
        System.out.println("Final Grade       : " + getGrade());
        System.out.println("====================================");
    }
}
public class GradeCalculatorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        Student student = new Student(name);
        int subjects;
        while (true) {
            System.out.print("Enter Number of Subjects: ");
            if (sc.hasNextInt()) {
                subjects = sc.nextInt();
                if (subjects > 0) {
                    break;
                } else {
                    System.out.println("Number of subjects must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid integer.");
                sc.next();
            }
        }
        for (int i = 1; i <= subjects; i++) {
            while (true) {
                System.out.print("Enter Marks for Subject " + i + " (0-100): ");
                if (sc.hasNextDouble()) {
                    double mark = sc.nextDouble();
                    try {
                        student.addMark(mark);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("Invalid input! Please enter numeric marks only.");
                    sc.next();
                }
            }
        }
        student.displayReport();
        sc.close();
    }
}