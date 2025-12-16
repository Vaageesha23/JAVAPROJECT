package service;

import model.Mark;
import model.Student;

import java.util.*;

public class AnalyticsServiceImpl implements AnalyticsService {

    private GradeStrategy gradeStrategy = new LetterGradeStrategy();

    @Override
    public void computeTotals(List<Student> students, List<Mark> marks) {
        for (Student student : students) {
            double total = marks.stream()
                    .filter(m -> m.getStudentId().equals(student.getId()))
                    .mapToDouble(Mark::getScore)
                    .sum();

            student.setTotalMarks(total);
        }
    }

    @Override
    public void computeGrades(List<Student> students) {
        for (Student s : students) {
            s.setGrade(gradeStrategy.assignGrade(s.getTotalMarks()));
        }
    }

    @Override
    public void rankStudents(List<Student> students) {
        students.sort((a, b) -> Double.compare(b.getTotalMarks(), a.getTotalMarks()));
    }
}
