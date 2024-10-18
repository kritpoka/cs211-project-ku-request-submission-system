package ku.cs.services.comparators;

import ku.cs.models.requests.types.Request;

import java.util.Comparator;

public class RequestUpdateAtComparator implements Comparator<Request> {
    @Override
    public int compare(Request request, Request other) {
        return other.getUpdatedAt().compareTo(request.getUpdatedAt());
    }
}
