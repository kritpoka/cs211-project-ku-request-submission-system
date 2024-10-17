package ku.cs.models.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.models.users.roles.User;
import ku.cs.services.Utils;
import ku.cs.services.Validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;


public class UserList {
    private ArrayList<Object> users;
    private StudentList studentList;
    private AdvisorList advisorList;
    private DepartmentStaffList departmentStaffList;
    private FacultyStaffList facultyStaffList;
    private AdminList adminList;
    private Validator validator = new Validator();

    public UserList() {
        studentList = new StudentList();
        advisorList = new AdvisorList();
        departmentStaffList = new DepartmentStaffList();
        facultyStaffList = new FacultyStaffList();
        adminList = new AdminList();

        users = new ArrayList<>() {
            {
                addAll(studentList.getStudents());
                addAll(advisorList.getAdvisors());
                addAll(departmentStaffList.getDepartmentStaffs());
                addAll(facultyStaffList.getFacultyStaffs());
                addAll(adminList.getAdmins());
            }
        };
    }

    public void saveAll() {
        studentList.save();
        advisorList.save();
        departmentStaffList.save();
        facultyStaffList.save();
        adminList.save();
    }

    @SafeVarargs
    private Object findOne(Predicate<Object> ... predicates) {
        Predicate<Object> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return users
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Object findByUsername(String username) {
        return findOne(
                obj -> ((User)obj).isUsername(username)
        );
    }

    public Object findByStudentId(String id) {
        return findOne(
                obj -> obj instanceof Student,
                obj -> ((Student) obj).isId(id)
        );
    }

    public Object findByFullName(String fullName) {
        return findOne(
                obj -> ((User) obj).isFullName(fullName)
        );
    }

    public Object findByAdvisorCode(String advisorCode) {
        return findOne(
                obj -> obj instanceof Advisor,
                obj -> ((Advisor) obj).isAdvisorCode(advisorCode)
        );
    }

    @SafeVarargs
    public final List<Object> getUsers(Predicate<Object>... predicates) {
        Predicate<Object> allPredicate = Stream.of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return users.stream().filter(allPredicate).toList();
    }

    public void sort(Comparator cmp){
        Collections.sort(users, cmp);
    }

    public User login(String username, String password) {
        User user = (User)findByUsername(username);

        if (user == null || !user.comparePassword(password))
            throw new IllegalArgumentException("ชื่อผู้ใช้งานหรือรหัสผ่านไม่ถูกต้อง");

        if (user.isSuspended())
            throw new IllegalArgumentException("บัญชีของคุณถูกระงับโปรดติดต่อผู้ดูแลระบบ");

        return user;
    }

    public void register(String studentId, String firstName, String lastName, String email, String username, String password) {
        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isStudentID(studentId))
            throw new IllegalArgumentException("รูปแบบรหัสนิสิตไม่ถูกต้อง");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (!validator.isEmail(email))
            throw new IllegalArgumentException("รูปแบบอีเมลไม่ถูกต้อง");

        if (!validator.min(username, 6))
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้ต้องมีอย่างน้อย 6 ตัวอักษร");

        if (!validator.min(password, 6))
            throw new IllegalArgumentException("รหัสผ่านต้องมีอย่างน้อย 6 ตัวอักษร");

        if (findByUsername(username) != null)
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้งานมีอยู่ในระบบอยู่แล้ว");

        Student student = (Student)findByStudentId(studentId);
        if (student == null)
            throw new IllegalArgumentException("ไม่สามารถสมัครสมาชิกได้เนื่องจากไม่พบข้อมูลนิสิตในระบบ");

        if (!student.getUsername().equals("null"))
            throw new IllegalArgumentException("พบนิสิตในระบบอยู่แล้ว ไม่สามารถสมัครสมาชิกซ้ำได้");

        if (!student.isFullName(firstName + " " + lastName) || !student.isEmail(email))
            throw new IllegalArgumentException("ข้อมูลนิสิตไม่ตรงกับข้อมูลในระบบเจ้าหน้าที่");

        student.setUsername(username);
        student.setPassword(password);
        saveAll();
    }

    public void setupPassword(String password, String username) {
        User user = (User)findByUsername(username);

        if (user == null)
            throw new IllegalArgumentException("ไม่พบบัญชีผู้ใช้งานในระบบ");

        if (!validator.min(password, 6))
            throw new IllegalArgumentException("รหัสผ่านต้องมีอย่างน้อย 6 ตัวอักษร");

        user.setPassword(password);
        user.setLastLogin(Utils.getTimestampNow());
        saveAll();
    }

    public void changePassword(String oldPassword, String newPassword, String username) {
        User user = (User)findByUsername(username);

        if (user == null)
            throw new IllegalArgumentException("ไม่พบบัญชีผู้ใช้งานในระบบ");

        if (!validator.min(newPassword, 6))
            throw new IllegalArgumentException("รหัสผ่านต้องมีอย่างน้อย 6 ตัวอักษร");

        if (!user.comparePassword(oldPassword))
            throw new IllegalArgumentException("รหัสผ่านเก่าไม่ถูกต้อง");

        user.setPassword(newPassword);
        saveAll();
    }

    public void changeProfileImage(String path, String username) {
        User user = (User)findByUsername(username);

        if (user == null)
            throw new IllegalArgumentException("ไม่พบบัญชีผู้ใช้งานในระบบ");

        user.setProfileImage(path);
        saveAll();
    }

    public void updateUserStatusByUsername(boolean status, String username) {
        User user = (User)findByUsername(username);

        if (user == null)
            throw new IllegalArgumentException("ไม่พบบัญชีผู้ใช้งานในระบบ");

        user.setStatus(status);
        saveAll();
    }

    public void updatePersonnelByUsername(String firstName, String lastName, String username, String advisorCode, Faculty faculty, Department department, UserRole role, String oldUsername) {
        String fullName = firstName + " " + lastName;

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (faculty == null)
            throw new IllegalArgumentException("เลือกคณะที่สังกัด");

        if (role != UserRole.FACULTY_STAFF)
            if (department == null)
                throw new IllegalArgumentException("เลือกภาควิชาที่สังกัด");

        User user = (User) findByUsername(oldUsername);

        if (role == UserRole.ADVISOR) {
            if (advisorCode.isEmpty())
                throw new IllegalArgumentException("รูปแบบรหัสอาจารย์ไม่ถูกต้อง");
            else if (!((Advisor) user).isAdvisorCode(advisorCode))
                if (findByAdvisorCode(advisorCode) != null)
                    throw new IllegalArgumentException("รหัสอาจารย์นี้มีอยู่ในระบบอยู่แล้ว");
        }

        if (!username.equals(oldUsername))
            if (findByUsername(username) != null)
                throw new IllegalArgumentException("บัญชีผู้ใช้งานนี้มีอยู่ในระบบอยู่แล้ว");

        if (!user.isFullName(fullName))
            if (findByFullName(fullName) != null)
                throw new IllegalArgumentException("ชื่อจริงและนามสกุลนี้มีอยู่ในระบบอยู่แล้ว");

        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);

        if (role == UserRole.ADVISOR)
            ((Advisor)user).setAdvisorCode(advisorCode);

        ((Personnel)user).setFaculty(faculty);
        ((Personnel)user).setDepartment(department);

        saveAll();
    }

    public void updateStudentByStudentId(String firstName, String lastName, String email, String studentId, Advisor advisor, String oldStudentId) {
        Student student = (Student)findByStudentId(oldStudentId);

        if (student == null)
            throw new IllegalArgumentException("ไม่พบบัญชีผู้ใช้งานในระบบ");

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (!student.isId(studentId) && findByStudentId(studentId) != null)
            throw new IllegalArgumentException("รหัสนิสิตนี้มีอยู่ในระบบอยู่แล้ว");

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setStudentId(studentId);
        student.setAdvisor(advisor);
        saveAll();
    }
}
