package ku.cs.services.converters;

import javafx.util.StringConverter;
import ku.cs.models.faculties.Department;

public class DepartmentConverter extends StringConverter<Department> {
    @Override
    public Department fromString(String departmentAsString) {
        String[] data = departmentAsString.split(" ");

        return new Department(data[0], data[1], data[2]);
    }

    @Override
    public String toString(Department department) {
        return department.getName();
    }
}
