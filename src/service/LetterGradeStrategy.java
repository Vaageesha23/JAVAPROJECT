package service;

public class LetterGradeStrategy implements GradeStrategy {

    @Override
    public String assignGrade(double totalMarks) {
        if (totalMarks >= 90) return "A";
        if (totalMarks >= 75) return "B";
        if (totalMarks >= 60) return "C";
        return "D";
    }
}
