package ku.cs.models.faculties;

import ku.cs.services.datasources.faculties.DepartmentListDatasource;

import java.util.ArrayList;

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

    public ArrayList<Department> getDepartments() {
        return departments;
    }
}
