package ku.cs.models.users;

import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.services.datasources.users.DepartmentStaffDatasource;

import java.util.ArrayList;

public class DepartmentStaffList {
    private ArrayList<DepartmentStaff> departmentStaffs;
    private DepartmentStaffDatasource datasource;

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

    public void addNewDepartmentStaff(DepartmentStaff departmentStaff) {
        departmentStaffs.add(departmentStaff);
    }

    public void add(DepartmentStaff departmentStaff) {
        departmentStaffs.add(departmentStaff);
    }

    public ArrayList<DepartmentStaff> getDepartmentStaffs() {
        return departmentStaffs;
    }
}
