package ku.cs.models.faculties;

import ku.cs.services.Validator;
import ku.cs.services.datasources.faculties.DepartmentListDatasource;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class DepartmentList {
    private ArrayList<Department> departments;
    private DepartmentListDatasource datasource;
    private Validator validator = new Validator();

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

    @SafeVarargs
    private Department findOne(Predicate<Department>... predicates) {
        Predicate<Department> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return departments
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Department findByCode(String code) {
        return findOne(department -> department.isCode(code));
    }

    public Department findByName(String name) {
        return findOne(department -> department.isName(name));
    }

    @SafeVarargs
    public final List<Department> getDepartments(Predicate<Department>... predicates) {
        Predicate<Department> allPredicate = Stream.of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return departments.stream().filter(allPredicate).toList();
    }

    public void addNewDepartment(String code, String name, Faculty faculty) {
        if (!validator.isAlphaNumber(code))
            throw new IllegalArgumentException("รหัสภาควิชาต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");

        if (!validator.isThai(name))
            throw new IllegalArgumentException("ชื่อภาควิชาต้องเป็นภาษาไทยเท่านั้น");

        if (faculty == null)
            throw  new IllegalArgumentException("กรุณาเลือกคณะที่สังกัด");

        if (findByCode(code) != null)
            throw  new IllegalArgumentException("รหัสภาควิชานี้มีอยู่ในระบบอยู่แล้ว");

        if (findByName(name) != null)
            throw new IllegalArgumentException("ชื่อภาควิชานี้มีอยู่ในระบบอยู่แล้ว");


        departments.add(
                new Department(
                        code,
                        name,
                        faculty.getCode()
                )
        );
        save();
    }

    public void updateDepartmentByCode(String code, String name, Faculty faculty, String oldCode) {
        if (!validator.isAlphaNumber(code))
            throw new IllegalArgumentException("รหัสภาควิชาต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");

        if (!validator.isThai(name))
            throw new IllegalArgumentException("ชื่อภาควิชาต้องเป็นภาษาไทยเท่านั้น");

        if (faculty == null)
            throw  new IllegalArgumentException("กรุณาเลือกคณะที่สังกัด");

        Department department = findByCode(oldCode);

        if (!department.isCode(code) && findByCode(code) != null)
                throw new IllegalArgumentException("รหัสภาควิชานี้มีอยู่ในระบบอยู่แล้ว");

        if (!department.isName(code) && findByName(name) != null)
                throw new IllegalArgumentException("ชื่อภาควิชานี้มีอยู่ในระบบอยู่แล้ว");

        department.setCode(code);
        department.setName(name);
        department.setFacultyCode(faculty.getCode());
        save();
    }
}
