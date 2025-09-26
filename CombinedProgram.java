import java.io.*;
import java.util.*;

// Part B: Student class for serialization
class Student implements Serializable {
    int studentID;
    String name;
    String grade;

    Student(int id, String name, String grade) {
        this.studentID = id;
        this.name = name;
        this.grade = grade;
    }

    void display() {
        System.out.println("ID: " + studentID + ", Name: " + name + ", Grade: " + grade);
    }
}

// Part C: Employee class for management system
class Employee implements Serializable {
    int id;
    String name, designation;
    double salary;

    Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary);
    }
}

public class CombinedProgram {
    static Scanner sc = new Scanner(System.in);
    static String employeeFile = "employees.dat";
    static String studentFile = "student.dat";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Combined Java Program ---");
            System.out.println("1. Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Serialize/Deserialize Student");
            System.out.println("3. Employee Management System");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    sumOfIntegers();
                    break;
                case 2:
                    handleStudentSerialization();
                    break;
                case 3:
                    employeeMenu();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Part A: Sum of Integers Using Autoboxing/Unboxing
    static void sumOfIntegers() {
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter integers (type 'done' to finish):");

        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) break;
            try {
                int num = Integer.parseInt(input); // String to int
                numbers.add(num); // Autoboxing int -> Integer
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, enter integer only.");
            }
        }

        int sum = 0;
        for (Integer num : numbers) { // Unboxing Integer -> int
            sum += num;
        }
        System.out.println("Total sum: " + sum);
    }

    // Part B: Serialization and Deserialization of Student
    static void handleStudentSerialization() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        Student student = new Student(id, name, grade);

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(studentFile))) {
            oos.writeObject(student);
            System.out.println("Student serialized successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(studentFile))) {
            Student s = (Student) ois.readObject();
            System.out.println("Deserialized Student:");
            s.display();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Part C: Menu-Based Employee Management
    static void employeeMenu() {
        while (true) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, designation, salary);

        // Save employee to file
        try (ObjectOutputStream oos = new AppendableObjectOutputStream(new FileOutputStream(employeeFile, true))) {
            oos.writeObject(emp);
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void displayEmployees() {
        File file = new File(employeeFile);
        if (!file.exists() || file.length() == 0) {
            System.out.println("No employees to display.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(employeeFile))) {
            System.out.println("\n--- Employee Records ---");
            while (true) {
                Employee e = (Employee) ois.readObject();
                e.display();
            }
        } catch (EOFException e) {
            // End of file reached
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

// Helper class to append objects to file without writing header again
class AppendableObjectOutputStream extends ObjectOutputStream {
    public AppendableObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        File f = new File("employees.dat");
        if (f.length() == 0) {
            super.writeStreamHeader();
        } else {
            reset();
        }
    }
}
