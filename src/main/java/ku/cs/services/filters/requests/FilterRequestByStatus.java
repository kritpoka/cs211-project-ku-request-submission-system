package ku.cs.services.filters.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterRequestByStatus implements Predicate<Object> {
    private final RequestStatus status;

    public FilterRequestByStatus(RequestStatus status) {
        this.status = status;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request.isStatus(status);
    }
}
