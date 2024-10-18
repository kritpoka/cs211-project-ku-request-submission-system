package ku.cs.models.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Validator;
import ku.cs.services.datasources.users.StudentListDatasource;

import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StudentList {
    private ArrayList<Student> students;
    private StudentListDatasource datasource;

    private Validator validator = new Validator();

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

    @SafeVarargs
    private Student findOne(Predicate<Student>... predicates) {
        Predicate<Student> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return students
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Student findByStudentId(String id) {
        return findOne(student -> student.isId(id));
    }

    public Student findByAdvisor(Advisor advisor) {
        return findOne(student -> student.isAdvisor(advisor));
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addNewStudent(String email, String firstName, String lastName, String studentId, Faculty faculty, Department department, Advisor advisor) {
        if (!validator.isEmail(email))
            throw new IllegalArgumentException("รูปแบบอีเมลไม่ถูกต้อง");

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (!validator.isStudentID(studentId))
            throw new IllegalArgumentException("รูปแบบรหัสนิสิตไม่ถูกต้อง");

        if (faculty == null)
            throw new IllegalArgumentException("กรุณาเลือกคณะที่ต้องการให้สังกัด");

        if (department == null)
            throw new IllegalArgumentException("กรุณาเลือกภาควิชาที่ต้องการให้สังกัด");

        students.add(
                new Student(
                        null,
                        null,
                        email,
                        firstName,
                        lastName,
                        null,
                        0L,
                        true,
                        studentId,
                        faculty,
                        department,
                        advisor
                )
        );
        save();
    }
}
