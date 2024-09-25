package ku.cs.services.datasources.requests;

import ku.cs.models.requests.enums.RequestDescription;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.forms.LateRegistration;
import ku.cs.models.requests.forms.PostponeTuition;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class PostponeTuitionListDatasource extends Datasource<PostponeTuition> {
    public PostponeTuitionListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<PostponeTuition> read() {
        ArrayList<PostponeTuition> requests = new ArrayList<>();

        StudentList studentList = new StudentList();
        AdvisorList advisorList = new AdvisorList();
        ApproverList approverList = new ApproverList();

        try(BufferedReader buffer = this.readBuffer()){
            String line = "";

            while((line = buffer.readLine()) != null){
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                RequestStatus status = RequestStatus.values()[Integer.parseInt(data[1].trim())];
                RequestDescription description = RequestDescription.valueOf(data[2].trim());
                String rejectionReason = data[3].trim();

                Student student = studentList.findStudentByUsername(data[4].trim());
                Integer academicYear = Integer.parseInt(data[5].trim());
                String email = data[6].trim();
                String phoneNumber = data[7].trim();
                String reason = data[8].trim();
                Advisor advisor = advisorList.findAdvisorByCode(data[9].trim());

                Approver facultyApprover = approverList.findApproverById(data[10].trim());
                Approver departmentApprover = approverList.findApproverById(data[11].trim());

                String facultyAttachFile = data[12].trim();
                String departmentAttachFile = data[13].trim();

                Long facultyApprovedAt = Long.parseLong(data[14].trim());
                Long departmentApprovedAt = Long.parseLong(data[15].trim());
                Long createdAt = Long.parseLong(data[16].trim());
                Long updatedAt = Long.parseLong(data[17].trim());

                Integer atSemester = Integer.parseInt(data[18].trim());
                Integer atAcademicYear = Integer.parseInt(data[19].trim());


                requests.add(new PostponeTuition(
                        id,
                        status,
                        description,
                        rejectionReason,
                        student,
                        academicYear,
                        email,
                        phoneNumber,
                        reason,
                        advisor,
                        facultyApprover,
                        departmentApprover,
                        facultyAttachFile,
                        departmentAttachFile,
                        facultyApprovedAt,
                        departmentApprovedAt,
                        createdAt,
                        updatedAt,
                        atSemester,
                        atAcademicYear
                ));
            }
        } catch(Exception e) {
            throw new RuntimeException(e);
        }

        return requests;
    }

    @Override
    public void write(ArrayList<PostponeTuition> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (PostponeTuition request : data) {
                buffer.append(
                        String.join(",",
                                request.getId(),
                                String.valueOf(request.getStatus().ordinal()),
                                String.valueOf(request.getDescription().ordinal()),
                                request.getRejectReason(),
                                request.getStudent().getUsername(),
                                request.getAcademicYear().toString(),
                                request.getEmail(),
                                request.getPhoneNumber(),
                                request.getReason(),
                                request.getAdvisor().getAdvisorCode(),
                                request.getFacultyApprover().getId(),
                                request.getDepartmentApprover().getId(),
                                request.getFacultyAttachFile(),
                                request.getDepartmentAttachFile(),
                                request.getFacultyApprovedAt().toString(),
                                request.getDepartmentApprovedAt().toString(),
                                request.getCreatedAt().toString(),
                                request.getAtSemester().toString(),
                                request.getAtAcademicYear().toString()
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
