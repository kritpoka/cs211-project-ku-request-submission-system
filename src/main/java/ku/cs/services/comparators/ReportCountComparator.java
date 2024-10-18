package ku.cs.services.comparators;

import ku.cs.models.admins.Report;

import java.util.Comparator;

public class ReportCountComparator implements Comparator<Report> {
    @Override
    public int compare(Report report, Report other) {
        return other.getCount().compareTo(report.getCount());
    }
}
