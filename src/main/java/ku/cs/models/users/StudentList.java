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
}
