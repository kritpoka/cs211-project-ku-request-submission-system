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

    public ArrayList<Department> getDepartments(String facultyCode) {
        ArrayList<Department> list = new ArrayList<>();

        for (Department department : departments)
                if (department.isFacultyCode(facultyCode))
                    list.add(department);

        return list;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }

    public void addNewDepartment(Department department) {
        departments.add(department);
        save();
    }

    public Department findDepartmentByCode(String departmentCode) {
        for (Department department : departments) {
            if (department.isCode(departmentCode))
                return department;
        }

        return null;
    }

    public Department findDepartmentByName(String departmentName) {
        for (Department department : departments) {
            if (department.isName(departmentName))
                return department;
        }

        return null;
    }

    public void setDepartmentByCode(Department newDepartment, String DepartmentCode) {
        Department department = findDepartmentByCode(DepartmentCode);

        if (department == null)
            return;

        department.setCode(newDepartment.getCode());
        department.setName(newDepartment.getName());
        department.setFacultyCode(newDepartment.getFacultyCode());
    }

    public void setNewFacultyByFacultyCode(String newFacultyCode, String facultyCode) {
        for (Department department : departments)
            if (department.isFacultyCode(facultyCode))
                department.setFacultyCode(newFacultyCode);
    }

}
