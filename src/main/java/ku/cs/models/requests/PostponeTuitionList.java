package ku.cs.models.requests;

import ku.cs.models.requests.forms.PostponeTuition;
import ku.cs.services.datasources.requests.PostponeTuitionListDatasource;

import java.util.ArrayList;

public class PostponeTuitionList {
    private ArrayList<PostponeTuition> postponeTuitions;
    private PostponeTuitionListDatasource datasource;

    public PostponeTuitionList(){
        datasource = new PostponeTuitionListDatasource(
          "data/requests",
          "postpone-tuition-list.csv"
        );
        postponeTuitions = datasource.read();
    }

    public void save(){
        datasource.write(postponeTuitions);
    }

    public ArrayList<PostponeTuition> getPostponeTuitions() {
        return postponeTuitions;
    }

    public void add(PostponeTuition postponeTuition){
        postponeTuitions.add(postponeTuition);
    }
}
