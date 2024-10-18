package ku.cs.models.requests.logging;

import ku.cs.models.requests.enums.*;
import ku.cs.services.Utils;

public class RequestApprovalHistory {
    private String id;
    private String requestId;
    private String firstName;
    private String lastName;
    private RequestStatus status;
    private Long createdAt;

    public RequestApprovalHistory(String id, String requestId, String firstName, String lastName, RequestStatus status, Long createdAt) {
        this.id = id;
        this.requestId = requestId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }
}
