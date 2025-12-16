package report;

import model.Student;

import java.nio.file.*;
import java.util.List;

public class CsvReportWriter implements ReportWriter {

    @Override
    public void write(List<Student> students, String outputPath) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("Rank,ID,Name,Total,Grade\n");

        int rank = 1;
        for (Student s : students) {
            sb.append(rank++).append(",")
              .append(s.getId()).append(",")
              .append(s.getName()).append(",")
              .append(s.getTotalMarks()).append(",")
              .append(s.getGrade()).append("\n");
        }

        Files.write(Paths.get(outputPath), sb.toString().getBytes());
    }
}
