package ku.cs.models.users;

import ku.cs.models.users.roles.Student;
import ku.cs.services.datasources.users.StudentListDatasource;

import java.util.ArrayList;

public class StudentList {
    private ArrayList<Student> students;
    private StudentListDatasource datasource;

    public StudentList() {
        datasource = new StudentListDatasource(
                "data/users",
                "student-list.csv"
        );
        students = datasource.read();
    }

    public void save() {
        datasource.write(students);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addNewStudent(Student student) {
        students.add(student);
        save();
    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.isId(id)) {
                return student;
            }
        }
        
        return null;
    }

    public Student findStudentByUsername(String username) {
        for (Student student : students) {
            if (student.isUsername(username)) {
                return student;
            }
        }

        return null;
    }
}
