package ku.cs.services.datasources.requests;

import ku.cs.models.requests.types.PostponeTuition;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.util.ArrayList;

public class PostponeTuitionListDatasource extends Datasource<PostponeTuition> {
    public PostponeTuitionListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<PostponeTuition> read() {
        ArrayList<PostponeTuition> postponeTuitions = new ArrayList<>();

        try(BufferedReader buffer = this.readBuffer()){
            String line = "";

            while((line = buffer.readLine()) != null){
                if(line.isEmpty()){
                    continue;
                }

                String[] data = line.split(",");

                String firstName = data[0].trim();
                String lastName = data[1].trim();
                String studentId = data[2].trim();
                String level = data[3].trim();
                String phone = data[4].trim();
                String faculty = data[5].trim();
                String department = data[6].trim();
                String advisor = data[7].trim();
                String email = data[8].trim();
                String date = data[9].trim();

                String semester = data[10].trim();
                String academicYear = data[11].trim();
                String reason = data[12].trim();

                postponeTuitions.add(new PostponeTuition(firstName, lastName, studentId, level, phone, faculty, department, advisor, email, date, semester, academicYear, reason));
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }

        return postponeTuitions;
    }

    @Override
    public void write(ArrayList<PostponeTuition> data) {

    }
}
