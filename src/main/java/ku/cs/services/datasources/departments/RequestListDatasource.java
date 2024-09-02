package ku.cs.services.datasources.departments;

import ku.cs.models.departments.DepartmentRequest;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.util.ArrayList;

public class RequestListDatasource extends Datasource<DepartmentRequest> {

    public RequestListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<DepartmentRequest> read() {
        ArrayList<DepartmentRequest> departmentRequests = new ArrayList<>();

        try(BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while((line = buffer.readLine()) != null){
                if(line.isEmpty()){
                    continue;
                }

                String[] data = line.split(",");

                String studentId = data[0].trim();
                String name = data[1].trim();
                String requestType = data[2].trim();
                String requestStatus = data[3].trim();
                String advisor = data[4].trim();
                String dateTime = data[5].trim();

                departmentRequests.add(new DepartmentRequest(studentId, name, requestType, requestStatus, advisor, dateTime));
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }

        return departmentRequests;
    }

    @Override
    public void write(ArrayList<DepartmentRequest> data) {

    }
}
