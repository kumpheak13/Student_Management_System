import java.sql.*;
import java.util.*;

public class StudentRepository {

    private Student Student;

    // 1. Add student
    public Student saveNewStudent(Student student) {
        String sql = """
            INSERT INTO student(name, age, email, grade, score) 
            VALUES(?, ?, ?, ?, ?)
            """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getName());
            statement.setInt(2, student.getAge());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getGrade());
            statement.setInt(5, student.getScore());
            int rowAffected = statement.executeUpdate();
            if (rowAffected > 0) {
                System.out.println(student.getName() + " has been saved successfully!");
                return Student;
                }
        } catch (Exception exception) {
            System.out.println("Problem during save new student: " + exception.getMessage());
        }
        return null;
    }

    // 2. View all students
    public List<Student> viewAllStudents() {
        List<Student> studentList = new ArrayList<>();
        String sql = """
                SELECT * FROM student
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setAge(resultSet.getInt("age"));
                student.setEmail(resultSet.getString("email"));
                student.setGrade(resultSet.getString("grade"));
                student.setScore(resultSet.getInt("score"));
                studentList.add(student);
            }
        } catch (Exception exception) {
            System.out.println("Problem during get all student: " + exception.getMessage());
        }
        return studentList;
    }

    // 3. Update student
    public Student updateStudentById(Student student) {
        String sql = """
                UPDATE student SET name=?, age=?, email=?, grade=?, score=? WHERE id=?
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getName());
            statement.setInt(2, student.getAge());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getGrade());
            statement.setInt(5, student.getScore());
            statement.setInt(6, student.getId());
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully!");
                return student;
            } else {
                System.out.println("Student not found!");
            }
        } catch (Exception exception) {
            System.out.println("Problem during update student: " + exception.getMessage());
        }
        return student;
    }

    // 4. Delete student by id
    public int deleteStudentyId(int id) {
        String sql = """
                DELETE FROM student WHERE id=?
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rowAffected = statement.executeUpdate();
            if (rowAffected > 0) {
                System.out.println("Student deleted successfully!");
                return rowAffected;
            }
        }catch (Exception exception) {
            System.out.println("Problem during delete student: " + exception.getMessage());
        }
        return 0;
    }

    // 5. Find by grade
    public List<Student> findStudentByGrade(String grade) {
        List<Student> studentList = new ArrayList<>();
        String sql = """
                SELECT * FROM student WHERE grade=?
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, grade);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setAge(resultSet.getInt("age"));
                student.setEmail(resultSet.getString("email"));
                student.setGrade(resultSet.getString("grade"));
                student.setScore(resultSet.getInt("score"));
                studentList.add(student);
            }
        } catch (Exception exception) {
            System.out.println("Problem during find student by grade: " + exception.getMessage());
        }
        return studentList;
    }

    // 6. Find top students (score >= 90)
    public List<Student> findTopStudents() {
        List<Student> studentList = new ArrayList<>();
        String sql = """
                SELECT * FROM student WHERE score >= 90
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Student student = new Student();
                student.setId(resultSet.getInt("id"));
                student.setName(resultSet.getString("name"));
                student.setAge(resultSet.getInt("age"));
                student.setEmail(resultSet.getString("email"));
                student.setGrade(resultSet.getString("grade"));
                student.setScore(resultSet.getInt("score"));
                studentList.add(student);
            }
        }  catch (Exception exception) {
            System.out.println("Problem during find top students: " + exception.getMessage());
        }
        return studentList;
    }

    // 7. Calculate average score
    public double calculateStudentAverage() {
        String sql = """
                SELECT AVG(score) AS average_score FROM student
                """;
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            if (resultSet.next()) {
                return resultSet.getDouble("average_score");
            }
        } catch (Exception exception) {
            System.out.println("Problem during calculate average score: " + exception.getMessage());
        }
        return 0;
    }
}
