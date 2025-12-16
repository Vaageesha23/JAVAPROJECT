package model;

public class Mark {
    private String studentId;
    private String subject;
    private double score;

    public Mark(String studentId, String subject, double score) {
        this.studentId = studentId;
        this.subject = subject;
        this.score = score;
    }

    public String getStudentId() { return studentId; }
    public String getSubject() { return subject; }
    public double getScore() { return score; }
}
