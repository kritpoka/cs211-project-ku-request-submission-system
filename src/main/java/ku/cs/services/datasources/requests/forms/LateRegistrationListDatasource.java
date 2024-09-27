package ku.cs.services.datasources.requests.forms;


import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.approvers.RequestApproverList;
import ku.cs.models.requests.forms.enums.RequestDescription;
import ku.cs.models.requests.forms.enums.RequestStatus;
import ku.cs.models.requests.forms.types.LateRegistration;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.roles.Admin;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class LateRegistrationListDatasource extends Datasource<LateRegistration> {
    public LateRegistrationListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<LateRegistration> read() {
        ArrayList<LateRegistration> approvers = new ArrayList<>();

        StudentList studentList = new StudentList();
        AdvisorList advisorList = new AdvisorList();
        RequestApproverList requestApproverList = new RequestApproverList();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                RequestStatus status = RequestStatus.values()[Integer.parseInt(data[1].trim())];
                RequestDescription description = RequestDescription.values()[Integer.parseInt(data[2].trim())];
                String rejectReason = data[3].trim();
                Student student = studentList.findStudentById(data[4].trim());
                Integer academicYear = Integer.parseInt(data[5].trim());
                String email = data[6].trim();
                String phoneNumber = data[7].trim();
                String reason = data[8].trim();
                Advisor advisor = advisorList.findAdvisorByCode(data[9].trim());

                ArrayList<RequestApprover> requestApprovers = new ArrayList<>();

                for (String str : data[10].trim().split("|")) {
                    requestApprovers.add(
                            requestApproverList.findRequestApproverById(str.trim())
                    );
                }

                Long createdAt = Long.parseLong(data[11].trim());
                Long updatedAt = Long.parseLong(data[12].trim());

                String attachFile = data[13].trim();

                approvers.add(new LateRegistration(
                        id,
                        status,
                        description,
                        rejectReason,
                        student,
                        academicYear,
                        email,
                        phoneNumber,
                        reason,
                        advisor,
                        requestApprovers,
                        createdAt,
                        updatedAt,
                        attachFile
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return approvers;
    }

    @Override
    public void write(ArrayList<LateRegistration> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (LateRegistration request : data) {
                ArrayList<String> approversId = new ArrayList<>();

                for (RequestApprover approver : request.getApprovers()) {
                    approversId.add(approver.getId());
                }

                buffer.append(
                        String.join(",",
                                request.getId(),
                                String.valueOf(request.getStatus().ordinal()),
                                String.valueOf(request.getDescription().ordinal()),
                                request.getRejectReason(),
                                request.getStudent().getStudentId(),
                                request.getAcademicYear().toString(),
                                request.getEmail().toString(),
                                request.getPhoneNumber().toString(),
                                request.getReason(),
                                request.getAdvisor().getAdvisorCode(),
                                String.join("|", approversId),
                                request.getCreatedAt().toString(),
                                request.getUpdatedAt().toString(),
                                request.getAttachFile()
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
