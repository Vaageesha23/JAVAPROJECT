package report;

public class ReportFactory {

    public static ReportWriter getWriter(String type) {
        if (type.equals("csv"))
            return new CsvReportWriter();
        return null;
    }
}
