package ku.cs.models.users;

import java.util.ArrayList;

import ku.cs.models.users.roles.*;

public class UserList {
    private ArrayList<Object> users;

    private final StudentList studentList;
    private final AdvisorList advisorList;
    private final DepartmentStaffList departmentStaffList;
    private final FacultyStaffList facultyStaffList;
    private final AdminList adminList;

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
        adminList.save();
        studentList.save();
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

        return ((User)obj).comparePassword(password) ? obj : null;
    }

    public ArrayList<Object> getUsers() {
        return users;
    }
}
