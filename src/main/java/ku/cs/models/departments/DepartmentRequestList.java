package ku.cs.models.departments;

import ku.cs.services.datasources.departments.RequestListDatasource;

import java.util.ArrayList;

public class DepartmentRequestList {
    private ArrayList<DepartmentRequest> departmentRequests;
    private RequestListDatasource datasource;

    public DepartmentRequestList() {
        datasource = new RequestListDatasource(
          "data/departments"  ,
          "department-request-list.csv"
        );
        departmentRequests = datasource.read();
    }

    public void save(){
        datasource.write(departmentRequests);
    }

    public ArrayList<DepartmentRequest> getRequests() {
        return departmentRequests;
    }
}
