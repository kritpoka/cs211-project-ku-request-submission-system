package ku.cs.services.datasources.requests.logging;


import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class RequestApprovalHistoryListDatasource extends Datasource<RequestApprovalHistory> {
    public RequestApprovalHistoryListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<RequestApprovalHistory> read() {
        ArrayList<RequestApprovalHistory> histories = new ArrayList<>();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                String requestId = data[1].trim();
                String firstName = data[2].trim();
                String lastName = data[3].trim();
                RequestApprovalLevel level = RequestApprovalLevel.values()[Integer.parseInt(data[4].trim())];
                boolean accepted = Boolean.parseBoolean(data[5].trim());
                Long createdAt = Long.parseLong(data[6].trim());

                histories.add(
                        new RequestApprovalHistory(
                                id,
                                requestId,
                                firstName,
                                lastName,
                                level,
                                accepted,
                                createdAt
                        )
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return histories;
    }

    @Override
    public void write(ArrayList<RequestApprovalHistory> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (RequestApprovalHistory history : data) {

                buffer.append(
                        String.join(",",
                                history.getId(),
                                history.getRequestId(),
                                history.getFirstName(),
                                history.getLastName(),
                                String.valueOf(history.getLevel().ordinal()),
                                String.valueOf(history.isAccepted()),
                                history.getCreatedAt().toString()
                        )
                );
                buffer.append("\n");
            }

            buffer.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
