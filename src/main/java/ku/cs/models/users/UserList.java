package ku.cs.models.users;

import java.util.ArrayList;

import ku.cs.models.users.roles.*;
import ku.cs.services.Utils;

public class UserList {
    private ArrayList<Object> users;

    private StudentList studentList;
    private AdvisorList advisorList;
    private DepartmentStaffList departmentStaffList;
    private FacultyStaffList facultyStaffList;
    private AdminList adminList;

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

    public void addNewStudent(String email, String firstName, String lastName, String studentId, String facultyCode, String departmentCode){
        Student student = new Student(
                "",
                "",
                email,
                firstName,
                lastName,
                "",
                "",
                false,
                studentId,
                facultyCode,
                departmentCode
        );

        studentList.add(student);
        users.add((Object)student);
    }

    public Object findByUsername(String username) {
        for (Object obj : users)
            if (((User)obj).isUsername(username))
                return obj;

        return null;
    }

    public Object login(String username, String password) {
        Object obj = findByUsername(username);

        if (obj == null)
            return null;

        User user = (User) obj;
        boolean isValid = user.comparePassword(password);

        if (isValid) {
            user.setLastLogin(Utils.getDateTimeNow());
            saveAll();

            return obj;
        }

        return null;
    }

    public boolean setBannedUserByUsername(String username, boolean status) {
        User user = (User)findByUsername(username);

        if (user == null)
            return false;

        user.setIsBanned(status);

        return true;
    }

    public ArrayList<Object> getUsers() {
        return users;
    }
}
