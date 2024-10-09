package ku.cs.services.filters.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;

import java.util.function.Predicate;

public class FilterRequestByStatusDetail implements Predicate<Object> {
    private final RequestStatusDetail status;

    public FilterRequestByStatusDetail(RequestStatusDetail status) {
        this.status = status;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request.isStatusDetail(status);
    }
}
