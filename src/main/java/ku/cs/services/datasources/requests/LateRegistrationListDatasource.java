package ku.cs.services.datasources.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.Request;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.util.ArrayList;

public class LateRegistrationListDatasource extends Datasource<LateRegistration> {

    public LateRegistrationListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<LateRegistration> read() {
        ArrayList<LateRegistration> lateRegistrations = new ArrayList<>();

        try(BufferedReader buffer = this.readBuffer()){
            String line = "";

            while((line = buffer.readLine()) != null){
                if (line.isEmpty())
                    continue;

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

                String reason = data[10].trim();

                lateRegistrations.add(new LateRegistration(firstName, lastName, studentId, level, phone, faculty, department, advisor, email, date, reason));
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }

        return lateRegistrations;
    }

    @Override
    public void write(ArrayList<LateRegistration> data) {

    }
}
