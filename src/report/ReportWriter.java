package report;

import model.Student;
import java.util.List;

public interface ReportWriter {
	void write(List<Student> students, String outputPath) throws Exception;
}
