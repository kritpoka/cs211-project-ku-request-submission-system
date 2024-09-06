package ku.cs.models.faculties;

import ku.cs.services.datasources.faculties.DepartmentListDatasource;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class DepartmentList {
    private ArrayList<Department> departments;
    private DepartmentListDatasource datasource;

    public DepartmentList() {
        datasource = new DepartmentListDatasource(
                "data/faculties",
                "department-list.csv"
        );
        departments = datasource.read();
    }

    public void save() {
        datasource.write(departments);
    }

    public ArrayList<Department> getDepartmentsByFacultyCode(String facultyCode) {
        ArrayList<Department> list = new ArrayList<>();

        for (Department department : departments)
                if (department.isFacultyCode(facultyCode))
                    list.add(department);

        return list;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }

    public void changeDepartmentDataByCode(String departmentCode, String newDepartmentCode, String newDepartmentName, String facultyCode) {
        for (Department department : departments) {
            if (department.isCode(departmentCode)) {
                department.setCode(newDepartmentCode);
                department.setName(newDepartmentName);
                department.setFacultyCode(facultyCode);
            }
        }
    }
}
