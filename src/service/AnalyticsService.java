package service;

import model.Student;
import model.Mark;
import java.util.List;

public interface AnalyticsService {
    void computeTotals(List<Student> students, List<Mark> marks);
    void computeGrades(List<Student> students);
    void rankStudents(List<Student> students);
}
