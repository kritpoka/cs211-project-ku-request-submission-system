package ku.cs.models.users;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.enums.UserRole;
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
            if(obj instanceof Student)
                if (((Student)obj).isId(id))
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

        if (isValid)
            return obj;

        return null;
    }

    public boolean isUsernameExist(String username) {
        for (Object obj : users)
            if (((User)obj).isUsername(username))
                return true;

        return false;
    }

    public boolean isAdvisorCodeExist(String advisorCode) {
        for (Object obj : users)
            if (obj instanceof Advisor)
                if (((Advisor)obj).isAdvisorCode(advisorCode))
                    return true;

        return false;
    }
}
