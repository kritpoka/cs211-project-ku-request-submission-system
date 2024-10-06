package ku.cs.services.datasources.requests;


import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.courses.Course;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class CourseListDatasource extends Datasource<Course> {
    public CourseListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Course> read() {
        ArrayList<Course> courses = new ArrayList<>();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                String code = data[1].trim();
                String name = data[2].trim();
                String requestId = data[3].trim();

                courses.add(
                        new Course(
                                id,
                                code,
                                name,
                                requestId
                        )
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return courses;
    }

    @Override
    public void write(ArrayList<Course> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Course course : data) {

                buffer.append(
                        String.join(",",
                                course.getId(),
                                course.getCode(),
                                course.getLecturer(),
                                course.getRequestId()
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
