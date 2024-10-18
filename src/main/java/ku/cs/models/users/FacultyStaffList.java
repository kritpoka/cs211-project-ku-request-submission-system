package ku.cs.models.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.FacultyStaff;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.users.FacultyStaffDatasource;

import java.util.ArrayList;

public class FacultyStaffList {
    private ArrayList<FacultyStaff> facultyStaffs;
    private FacultyStaffDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public FacultyStaffList() {
        datasource = new FacultyStaffDatasource(
                "data/users",
                "faculty-staff-list.csv"
        );
        facultyStaffs = datasource.read();
    }

    public void save() {
        datasource.write(facultyStaffs);
    }

    public ArrayList<FacultyStaff> getFacultyStaffs() {
        return facultyStaffs;
    }

    public void addNewFacultyStaff(String username, String password, String firstName, String lastName, Faculty faculty) {
        userList = new UserList();

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (!validator.min(username, 6))
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้ต้องมีอย่างน้อย 6 ตัวอักษร");

        if (userList.findByUsername(username) != null)
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้งานมีอยู่ในระบบอยู่แล้ว");

        if (!validator.min(password, 6))
            throw new IllegalArgumentException("รหัสผ่านต้องมีอย่างน้อย 6 ตัวอักษร");

        if (faculty == null)
            throw new IllegalArgumentException("กรุณาเลือกคณะที่ต้องการให้สังกัด");

        facultyStaffs.add(
                new FacultyStaff(
                        username,
                        Utils.hashPassword(password),
                        null,
                        firstName,
                        lastName,
                        null,
                        0L,
                        true,
                        faculty
                )
        );
        save();
    }
}
