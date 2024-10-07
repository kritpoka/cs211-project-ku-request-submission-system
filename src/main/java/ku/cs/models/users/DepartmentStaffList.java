package ku.cs.models.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.users.DepartmentStaffDatasource;

import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class DepartmentStaffList {
    private ArrayList<DepartmentStaff> departmentStaffs;
    private DepartmentStaffDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public DepartmentStaffList() {
        datasource = new DepartmentStaffDatasource(
                "data/users",
                "department-staff-list.csv"
        );
        departmentStaffs = datasource.read();
    }

    public void save() {
        datasource.write(departmentStaffs);
    }

    public ArrayList<DepartmentStaff> getDepartmentStaffs() {
        return departmentStaffs;
    }

    public void addNewDepartmentStaff(String username, String password, String firstName, String lastName, Faculty faculty, Department department) {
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

        if (department == null)
            throw new IllegalArgumentException("กรุณาเลือกภาควิชาที่ต้องการให้สังกัด");

        departmentStaffs.add(
                new DepartmentStaff(
                        username,
                        Utils.hashPassword(password),
                        null,
                        firstName,
                        lastName,
                        null,
                        0L,
                        true,
                        faculty,
                        department
                )
        );
        save();
    }

}
