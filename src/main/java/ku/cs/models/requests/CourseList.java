package ku.cs.models.requests;

import ku.cs.models.requests.types.Course;
import ku.cs.services.datasources.requests.CourseListDatasource;

import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class CourseList {
    private ArrayList<Course> courses;
    private CourseListDatasource datasource;

    public CourseList(){
        datasource = new CourseListDatasource(
          "data/requests",
          "course-list.csv"
        );
        courses = datasource.read();
    }

    public void save(){
        datasource.write(courses);
    }

    @SafeVarargs
    private Course findOne(Predicate<Course>... predicates) {
        Predicate<Course> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return courses
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Course findById(String id){
        return findOne(courses -> courses.isId(id));
    }

    public void addNewCourse(String id, String code, String lecturer, String requestId) {
        courses.add(new Course(id, code, lecturer, requestId));
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }
}
