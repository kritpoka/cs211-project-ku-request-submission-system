package ku.cs.services.filters.faculties;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;

import java.util.function.Predicate;

public class FilterFacultyByName implements Predicate<Faculty> {
    private String keyword;
    private boolean contains;

    public FilterFacultyByName(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterFacultyByName(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Faculty faculty) {
        return contains ?
                faculty.getName().contains(keyword) :
                faculty.isName(keyword);
    }
}
