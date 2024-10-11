package ku.cs.models.requests.logging;

import ku.cs.models.requests.enums.*;
import ku.cs.services.Utils;

public class RequestApprovalHistory {
    private String id;
    private String requestId;
    private String firstName;
    private String lastName;
    private RequestApprovalLevel level;
    private boolean accepted;
    private Long createdAt;

    public RequestApprovalHistory(String id, String requestId, String firstName, String lastName, RequestApprovalLevel level, boolean accepted, Long createdAt) {
        this.id = id;
        this.requestId = requestId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.level = level;
        this.accepted = accepted;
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

    public RequestApprovalLevel getLevel() {
        return level;
    }

    public String getLevelLabel() {
        return Utils.getApprovalLevelLabel(level);
    }

    public boolean isAccepted() {
        return accepted;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }
}
