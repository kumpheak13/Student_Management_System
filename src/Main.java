import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        StudentRepository studentRepository = new StudentRepository();
        while (true) {
            System.out.println("=".repeat(50));
            System.out.println("           Student Management System            ");
            System.out.println("=".repeat(50));
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search by Grade");
            System.out.println("6. List Top Students");
            System.out.println("7. Calculate Average Score");
            System.out.println("8. Exit");
            System.out.print("Insert Option: ");

            int option = new Scanner(System.in).nextInt();
            switch (option) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = new Scanner(System.in).next();
                    System.out.print("Enter age: ");
                    int age = new Scanner(System.in).nextInt();
                    System.out.print("Enter email: ");
                    String email = new Scanner(System.in).next();
                    System.out.print("Enter grade (A-F): ");
                    String grade = new Scanner(System.in).next();
                    System.out.print("Enter score: ");
                    int score = new Scanner(System.in).nextInt();

                    Student student= new Student(0,name,age,email,grade,score);
                    studentRepository.saveNewStudent(student);
                }
                case 2 -> {
                    List<Student> list = studentRepository.viewAllStudents();
                    for (Student student : list) {
                        System.out.println("ID: " + student.getId() + "," + "Name: " + student.getName() + "," + "Age: " + student.getAge() + ","
                                + "Email: " + student.getEmail() + "," + "Grade: " + student.getGrade() + "," + "Score: " + student.getScore());
                    }
                }
                case 3 -> {
                    System.out.print("Enter student ID to update: ");
                    int id = new Scanner(System.in).nextInt();
                    System.out.print("Enter new name: ");
                    String name = new Scanner(System.in).nextLine();
                    System.out.print("Enter new age: ");
                    int age = new Scanner(System.in).nextInt();
                    System.out.print("Enter new email: ");
                    String email = new Scanner(System.in).nextLine();
                    System.out.print("Enter new grade: ");
                    String grade = new Scanner(System.in).nextLine();
                    System.out.print("Enter new score: ");
                    int score = new Scanner(System.in).nextInt();

                    Student student = new Student(id, name, age, email, grade, score);
                    student.setId(id);
                    studentRepository.updateStudentById(student);
                }
                case 4 -> {
                    System.out.print("Enter student ID to delete: ");
                    int id = new Scanner(System.in).nextInt();
                    studentRepository.deleteStudentyId(id);
                }
                case 5 -> {
                    System.out.print("Enter grade to search: ");
                    String grade = new Scanner(System.in).nextLine();
                    List<Student> studentList = studentRepository.findStudentByGrade(grade);
                    for (Student student : studentList) {
                        System.out.println("ID: " + student.getId() + "," + "Name: " + student.getName() + "," + "Age: " + student.getAge() + ","
                                + "Email: " + student.getEmail() + "," + "Grade: " + student.getGrade() + "," + "Score: " + student.getScore());
                    }
                }
                case 6 -> {
                    List<Student> studentList = studentRepository.findTopStudents();
                    for (Student student : studentList) {
                        System.out.println("ID: " + student.getId() + "," + "Name: " + student.getName() + "," + "Age: " + student.getAge() + ","
                                + "Email: " + student.getEmail() + "," + "Grade: " + student.getGrade() + "," + "Score: " + student.getScore());
                    }
                }
                case 7 -> {
                    double avg = studentRepository.calculateStudentAverage();
                    System.out.println("Average Score = " + avg);
                }
                case 8 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
}