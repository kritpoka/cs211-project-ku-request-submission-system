package ku.cs.services.datasources.requests;


import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.enums.RequestApproverStatus;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class RequestApproverListDatasource extends Datasource<RequestApprover> {
    public RequestApproverListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<RequestApprover> read() {
        ArrayList<RequestApprover> approvers = new ArrayList<>();
        ApproverList approverList = new ApproverList();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String approverId = data[0].trim();
                String requestId = data[1].trim();
                Approver approver = approverList.findById(data[2].trim());
                RequestApproverStatus status = RequestApproverStatus.values()[Integer.parseInt(data[3].trim())];
                Long createdAt = Long.parseLong(data[4].trim());

                approvers.add(
                        new RequestApprover(
                                approverId,
                                requestId,
                                approver,
                                status,
                                createdAt
                        )
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return approvers;
    }

    @Override
    public void write(ArrayList<RequestApprover> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (RequestApprover requestApprover : data) {

                buffer.append(
                        String.join(",",
                                requestApprover.getId(),
                                requestApprover.getRequestId(),
                                requestApprover.getApprover().getId(),
                                String.valueOf(requestApprover.getStatus().ordinal()),
                                requestApprover.getCreatedAt().toString()
                        )
                );
                buffer.append("\n");
            }

            buffer.flush();
            buffer.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
