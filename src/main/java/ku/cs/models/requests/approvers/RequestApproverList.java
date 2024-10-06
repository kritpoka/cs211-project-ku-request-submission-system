package ku.cs.models.requests.approvers;

import ku.cs.services.datasources.requests.RequestApproverListDatasource;

import java.util.ArrayList;

public class RequestApproverList {
    private ArrayList<RequestApprover> requestApprovers;
    private RequestApproverListDatasource datasource;

    public RequestApproverList(){
        datasource = new RequestApproverListDatasource(
          "data/requests",
          "request-approver-list.csv"
        );
        requestApprovers = datasource.read();
    }

    public void save(){
        datasource.write(requestApprovers);
    }

    public void add(RequestApprover requestApprover){
        requestApprovers.add(requestApprover);
    }

    public RequestApprover findRequestApproverById(String id){
        for (RequestApprover requestApprover : requestApprovers){
            if (requestApprover.isId(id)) {
                return requestApprover;
            }
        }

        return null;
    }

    public ArrayList<RequestApprover> getRequestApprovers() {
        return requestApprovers;
    }
}
