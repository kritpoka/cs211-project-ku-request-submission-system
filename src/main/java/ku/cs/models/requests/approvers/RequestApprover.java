package ku.cs.models.requests.approvers;

import ku.cs.models.users.roles.Approver;

public class RequestApprover {
    private String id;
    private String requestId;
    private Approver approver;
    private String attachFile;
    private Long createdAt;

    public RequestApprover(String id, String requestId, Approver approver, String attachFile, Long createdAt) {
        this.id = id;
        this.requestId = requestId;
        this.approver = approver;
        this.attachFile = attachFile;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getRequestId() {
        return requestId;
    }

    public Approver getApprover() {
        return approver;
    }

    public String getAttachFile() {
        return attachFile;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }
}
