package ku.cs.services.filters.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.types.Request;

import java.util.function.Predicate;

public class FilterRequestByStudentId implements Predicate<Object> {
    private final String studentId;
    private final boolean contains;

    public FilterRequestByStudentId(String studentId, boolean contains) {
        this.studentId = studentId;
        this.contains = contains;
    }

    public FilterRequestByStudentId(String studentId) {
        this.studentId = studentId;
        this.contains = false;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return contains ?
                request.getStudent().getStudentId().contains(studentId) :
                request.getStudent().isId(studentId);
    }
}
