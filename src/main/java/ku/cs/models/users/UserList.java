package ku.cs.models.users;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import ku.cs.models.users.roles.*;
import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;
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
                "data/users/images/default-profile.png",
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

    public void sort(Comparator<Object> cmp){
        Collections.sort(users, cmp);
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

    public void setUserFullNameByUsername(String firstName, String lastName, String username) {
        User user = (User)findByUsername(username);

        if (user == null)
            return;

        user.setFirstName(firstName);
        user.setLastName(lastName);
    }

    public boolean setUserUsernameByUsername(String newUsername, String oldUsername) {
        User user = (User)findByUsername(oldUsername);

        if (user == null || findByUsername(newUsername) != null)
            return false;

        user.setUsername(newUsername);

        return true;
    }

    public boolean setUserAdvisorCodeByUsername(String advisorCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null || !user.isRole(Role.ADVISOR))
            return false;

        ((Advisor)user).setAdvisorCode(advisorCode);

        return true;
    }

    public void setUserFacultyCodeByUsername(String facultyCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null)
            return;

        switch (user.getRole()) {
            case DEPARTMENT_STAFF -> ((DepartmentStaff) user).setFacultyCode(facultyCode);
            case FACULTY_STAFF -> ((FacultyStaff) user).setFacultyCode(facultyCode);
            case ADVISOR -> ((Advisor) user).setFacultyCode(facultyCode);
        }
    }

    public void setUserDepartmentCodeByUsername(String departmentCode, String username) {
        User user = (User) findByUsername(username);

        if (user == null)
            return;

        switch (user.getRole()) {
            case DEPARTMENT_STAFF -> ((DepartmentStaff) user).setDepartmentCode(departmentCode);
            case ADVISOR -> ((Advisor) user).setDepartmentCode(departmentCode);
        }
    }

    public void setNewFacultyCodeByFacultyCode(String newFacultyCode, String facultyCode) {
        for (Object obj : users)
            if (obj instanceof Staff staff)
                if (staff.isFacultyCode(facultyCode))
                    staff.setFacultyCode(newFacultyCode);
    }

    public void setNewDepartmentCodeByDepartmentCode(String newDepartmentCode, String departmentCode) {
        for (Object obj : users)
            if (obj instanceof Staff staff)
                if (staff.isDepartmentCode(departmentCode))
                    staff.setDepartmentCode(newDepartmentCode);
    }
}
