package ku.cs.models.users;

import java.util.ArrayList;

import ku.cs.models.users.roles.*;
import ku.cs.models.users.types.Role;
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
                0L,
                true,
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

    public Object findByEmail(String email) {
        for (Object obj : users)
            if (((User)obj).isEmail(email))
                return obj;

        return null;
    }

    public Object findByStudentId(String id) {
        for (Object obj : users)
            if (((User)obj).isEmail(id))
                return obj;

        return null;
    }

    public ArrayList<Object> getUsers() {
        return users;
    }

    public Object login(String username, String password) {
        Object obj = findByUsername(username);

        if (obj == null)
            return null;

        User user = (User) obj;
        boolean isValid = user.comparePassword(password);

        if (isValid) {
            user.setLastLogin(Utils.getTimestampNow());
            saveAll();

            return obj;
        }

        return null;
    }

    public void banUserByUsername(String username, boolean status) {
        User user = (User)findByUsername(username);

        if (user == null)
            return;

        user.setStatus(status);

    }

    public boolean isFullNameExist(String fullName) {
        for (Object obj : users) {
            if (((User)obj).isFullName(fullName))
                return true;
        }

        return false;
    }

    public boolean setFullNameByUsername(String firstName, String lastName, String username) {
        User user = (User)findByUsername(username);

        if (user == null || isFullNameExist(firstName + " " + lastName))
            return false;

        user.setFirstName(firstName);
        user.setLastName(lastName);

        return true;
    }


    public boolean setUsernameByOldUsername(String newUsername, String oldUsername) {
        User user = (User)findByUsername(oldUsername);

        if (user == null || findByUsername(newUsername) != null)
            return false;

        user.setUsername(newUsername);

        return true;
    }

    public boolean setAdvisorCodeByUsername(String advisorCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null || !user.isRole(Role.ADVISOR))
            return false;

        ((Advisor)user).setAdvisorCode(advisorCode);

        return true;
    }

    public void setFacultyCodeByUsername(String facultyCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null)
            return;

        switch (user.getRole()) {
            case DEPARTMENT_STAFF -> ((DepartmentStaff) user).setFacultyCode(facultyCode);
            case FACULTY_STAFF -> ((FacultyStaff) user).setFacultyCode(facultyCode);
            case ADVISOR -> ((Advisor) user).setFacultyCode(facultyCode);
        }
    }

    public void setDepartmentCodeByUsername(String departmentCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null)
            return;

        switch (user.getRole()) {
            case DEPARTMENT_STAFF -> ((DepartmentStaff) user).setDepartmentCode(departmentCode);
            case ADVISOR -> ((Advisor) user).setDepartmentCode(departmentCode);
        }
    }
}
