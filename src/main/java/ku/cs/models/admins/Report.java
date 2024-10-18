package ku.cs.models.admins;

public class Report {
    private String name;
    private Integer count;

    public Report(String name, Integer count) {
        this.name = name;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public Integer getCount() {
        return count;
    }
}
