package ku.cs.services.datasources.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.requests.logging.RequestApprovalHistoryList;
import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class OverCreditRegistrationListDatasource extends Datasource<OverCreditRegistration> {
    public OverCreditRegistrationListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<OverCreditRegistration> read() {
        ArrayList<OverCreditRegistration> requests = new ArrayList<>();

        StudentList studentList = new StudentList();
        AdvisorList advisorList = new AdvisorList();
        RequestApprovalHistoryList approvalLogList = new RequestApprovalHistoryList();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                RequestStatus status = RequestStatus.values()[Integer.parseInt(data[1].trim())];
                RequestStatusDetail statusDetail = RequestStatusDetail.values()[Integer.parseInt(data[2].trim())];
                String rejectReason = data[3].trim();
                Student student = studentList.findByStudentId(data[4].trim());
                Integer academicLevel = Integer.parseInt(data[5].trim());
                String phoneNumber = data[6].trim();
                String reason = data[7].trim();
                Advisor advisor = advisorList.findByCode(data[8].trim());

                ArrayList<RequestApprovalHistory> approvalHistories = new ArrayList<>();
                for (String str : data[9].trim().split("\\|")) {
                    approvalHistories.add(
                            approvalLogList.findById(str.trim())
                    );
                }

                String attachFile = data[10].trim();
                Long createdAt = Long.parseLong(data[11].trim());
                Long updatedAt = Long.parseLong(data[12].trim());

                String email = data[13].trim();
                Integer semester = Integer.parseInt(data[14].trim());
                Integer academicYear = Integer.parseInt(data[15].trim());
                Integer fromCredit = Integer.parseInt(data[16].trim());
                Integer toCredit = Integer.parseInt(data[17].trim());

                requests.add(new OverCreditRegistration(
                        id,
                        status,
                        statusDetail,
                        rejectReason,
                        student,
                        academicLevel,
                        phoneNumber,
                        reason,
                        advisor,
                        approvalHistories,
                        attachFile,
                        createdAt,
                        updatedAt,
                        email,
                        semester,
                        academicYear,
                        fromCredit,
                        toCredit
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return requests;
    }

    @Override
    public void write(ArrayList<OverCreditRegistration> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (OverCreditRegistration request : data) {
                ArrayList<String> historiesId = new ArrayList<>();

                for (RequestApprovalHistory history : request.getApprovalHistories())
                    historiesId.add(history.getId());

                buffer.append(
                        String.join(",",
                                request.getId(),
                                String.valueOf(request.getStatus().ordinal()),
                                String.valueOf(request.getStatusDetail().ordinal()),
                                request.getRejectReason() == null ? "" : request.getRejectReason(),
                                request.getStudent().getStudentId(),
                                request.getAcademicLevel().toString(),
                                request.getPhoneNumber().toString(),
                                request.getReason(),
                                request.getAdvisor().getAdvisorCode(),
                                String.join("\\|", historiesId),
                                request.getAttachFile(),
                                request.getCreatedAt().toString(),
                                request.getUpdatedAt().toString(),
                                request.getEmail().toString(),
                                request.getSemester().toString(),
                                request.getAcademicYear().toString(),
                                request.getFromCredit().toString(),
                                request.getToCredit().toString()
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
