package ku.cs.services.filters.requests;

import ku.cs.models.faculties.Faculty;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.types.Request;

import java.util.function.Predicate;

public class FilterRequestByFaculty implements Predicate<Object> {
    private final Faculty faculty;

    public FilterRequestByFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request
                .getStudent()
                .isFaculty(faculty);
    }
}
