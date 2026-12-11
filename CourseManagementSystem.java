package project_1;


import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class CourseNotFoundException extends Exception {
    public CourseNotFoundException(String message) {
        super(message);
    }
}

class DuplicateCourseException extends Exception {
    public DuplicateCourseException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Course {
    int courseId;
    String courseName;
    String instructor;
    String category;
    double coursePrice;

    Course(int courseId, String courseName,
           String instructor, String category,
           double coursePrice) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.category = category;
        this.coursePrice = coursePrice;
    }

    void display() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Category: " + category);
        System.out.println("Course Price: " + coursePrice);
        System.out.println("------------------------");
    }
}

public class CourseManagementSystem {

    static HashMap<Integer, Course> courses =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Course
    static void addCourse() throws DuplicateCourseException, InvalidPriceException {

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (courses.containsKey(id)) {
            throw new DuplicateCourseException(
                    "Course ID already exists!");
        }

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Instructor Name: ");
        String instructor = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Course Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Course price must be greater than zero!");
        }

        Course c = new Course(id, name, instructor,
                              category, price);

        courses.put(id, c);

        System.out.println("Course added successfully!");
    }

    // Display All Courses
    static void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available!");
            return;
        }

        for (Map.Entry<Integer, Course> entry :
                courses.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Course
    static void searchCourse() throws CourseNotFoundException {

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        if (!courses.containsKey(id)) {
            throw new CourseNotFoundException(
                    "Course not found!");
        }

        courses.get(id).display();
    }

    // Update Course
    static void updateCourse() throws CourseNotFoundException, InvalidPriceException {

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!courses.containsKey(id)) {
            throw new CourseNotFoundException(
                    "Course not found!");
        }

        Course c = courses.get(id);

        System.out.print("Enter New Course Name: ");
        c.courseName = sc.nextLine();

        System.out.print("Enter New Instructor: ");
        c.instructor = sc.nextLine();

        System.out.print("Enter New Category: ");
        c.category = sc.nextLine();

        System.out.print("Enter New Course Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid course price!");
        }

        c.coursePrice = price;

        System.out.println("Course updated successfully!");
    }

    // Delete Course
    static void deleteCourse() throws CourseNotFoundException {

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        if (!courses.containsKey(id)) {
            throw new CourseNotFoundException(
                    "Course not found!");
        }

        courses.remove(id);

        System.out.println("Course deleted successfully!");
    }

    // Search by Category
    static void searchByCategory() {

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        boolean found = false;

        for (Course c : courses.values()) {

            if (c.category.equalsIgnoreCase(category)) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No courses found in this category!");
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println("\n===== COURSE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Course");
                System.out.println("2. Display All Courses");
                System.out.println("3. Search Course");
                System.out.println("4. Update Course");
                System.out.println("5. Delete Course");
                System.out.println("6. Search By Category");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addCourse();
                        break;

                    case 2:
                        displayCourses();
                        break;

                    case 3:
                        searchCourse();
                        break;

                    case 4:
                        updateCourse();
                        break;

                    case 5:
                        deleteCourse();
                        break;

                    case 6:
                        searchByCategory();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (CourseNotFoundException |
                     DuplicateCourseException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
