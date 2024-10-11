package ku.cs.services.filters.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.types.Request;

import java.util.function.Predicate;

public class FilterRequestByStudentId implements Predicate<Object> {
    private final String studentId;

    public FilterRequestByStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request.getStudent().isId(studentId);
    }
}
