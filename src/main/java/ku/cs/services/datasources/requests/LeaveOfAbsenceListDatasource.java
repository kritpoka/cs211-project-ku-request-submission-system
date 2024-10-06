package ku.cs.services.datasources.requests;


import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.approvers.RequestApproverList;
import ku.cs.models.requests.courses.Course;
import ku.cs.models.requests.courses.CourseList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class LeaveOfAbsenceListDatasource extends Datasource<LeaveOfAbsence> {
    public LeaveOfAbsenceListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<LeaveOfAbsence> read() {
        ArrayList<LeaveOfAbsence> requests = new ArrayList<>();

        StudentList studentList = new StudentList();
        AdvisorList advisorList = new AdvisorList();
        RequestApproverList requestApproverList = new RequestApproverList();
        CourseList courseList = new CourseList();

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
                Student student = studentList.findStudentById(data[4].trim());
                Integer academicLevel = Integer.parseInt(data[5].trim());
                String phoneNumber = data[6].trim();
                String reason = data[7].trim();
                Advisor advisor = advisorList.findAdvisorByCode(data[8].trim());

                ArrayList<RequestApprover> requestApprovers = new ArrayList<>();
                for (String str : data[9].trim().split("|")) {
                    requestApprovers.add(
                            requestApproverList.findRequestApproverById(str.trim())
                    );
                }

                String attachFile = data[10].trim();
                Long createdAt = Long.parseLong(data[11].trim());
                Long updatedAt = Long.parseLong(data[12].trim());

                String address = data[13].trim();
                Integer leaveAmount = Integer.parseInt(data[14].trim());
                Integer fromSemester = Integer.parseInt(data[15].trim());
                Integer fromAcademicYear = Integer.parseInt(data[16].trim());
                Integer toSemester = Integer.parseInt(data[17].trim());
                Integer toAcademicYear = Integer.parseInt(data[18].trim());
                Integer atSemester = Integer.parseInt(data[19].trim());
                Integer atAcademicYear = Integer.parseInt(data[20].trim());

                ArrayList<Course> courses = new ArrayList<>();

                if (data.length > 21) {
                    for (String str : data[21].trim().split("|")) {
                        courses.add(
                                courseList.findCourseById(str)
                        );
                    }
                }

                requests.add(new LeaveOfAbsence(
                        id,
                        status,
                        statusDetail,
                        rejectReason,
                        student,
                        academicLevel,
                        phoneNumber,
                        reason,
                        advisor,
                        requestApprovers,
                        attachFile,
                        createdAt,
                        updatedAt,
                        address,
                        leaveAmount,
                        fromSemester,
                        fromAcademicYear,
                        toSemester,
                        toAcademicYear,
                        atSemester,
                        atAcademicYear,
                        courses
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return requests;
    }

    @Override
    public void write(ArrayList<LeaveOfAbsence> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (LeaveOfAbsence request : data) {
                ArrayList<String> approversId = new ArrayList<>();
                ArrayList<String> coursesId = new ArrayList<>();

                for (RequestApprover approver : request.getApprovers())
                    if (approver != null)
                        approversId.add(approver.getId());

                for (Course course : request.getCourses())
                    if (course != null)
                        coursesId.add(course.getId());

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
                                String.join("|", approversId),
                                request.getAttachFile(),
                                request.getCreatedAt().toString(),
                                request.getUpdatedAt().toString(),
                                request.getAddress(),
                                request.getLeaveAmount().toString(),
                                request.getFromSemester().toString(),
                                request.getFromAcademicYear().toString(),
                                request.getToSemester().toString(),
                                request.getToAcademicYear().toString(),
                                request.getAtSemester().toString(),
                                request.getAtAcademicYear().toString(),
                                String.join("|", coursesId)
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
