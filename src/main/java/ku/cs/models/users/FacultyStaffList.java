package ku.cs.models.users;

import ku.cs.models.users.roles.FacultyStaff;
import ku.cs.services.datasources.users.FacultyStaffDatasource;

import java.util.ArrayList;

public class FacultyStaffList {
    private ArrayList<FacultyStaff> facultyStaffs;
    private FacultyStaffDatasource datasource;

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

    public void add(FacultyStaff facultyStaff) {
        facultyStaffs.add(facultyStaff);
    }

    public void removeByObject(FacultyStaff facultyStaff) {
        facultyStaffs.remove(facultyStaff);
    }

    public ArrayList<FacultyStaff> getFacultyStaffs() {
        return facultyStaffs;
    }
}
