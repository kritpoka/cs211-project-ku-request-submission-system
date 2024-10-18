package ku.cs.services.filters.faculties;

import ku.cs.models.faculties.Department;

import java.util.function.Predicate;

public class FilterDepartmentByName implements Predicate<Department> {
    private String keyword;
    private boolean contains;

    public FilterDepartmentByName(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterDepartmentByName(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Department department) {
        return contains ?
                department.getName().contains(keyword) :
                department.isName(keyword);
    }
}
