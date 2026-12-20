package com.wtn.student_management.model;

public class Marks {

    private Long marksId;
    private Long studentId;
    private String subject;
    private double marksObtained;
    private double maximumMarks;

    public Marks() {
    }

    public Marks(Long marksId, Long studentId, String subject,
                 double marksObtained, double maximumMarks) {
        this.marksId = marksId;
        this.studentId = studentId;
        this.subject = subject;
        this.marksObtained = marksObtained;
        this.maximumMarks = maximumMarks;
    }

    public Long getMarksId() {
        return marksId;
    }

    public void setMarksId(Long marksId) {
        this.marksId = marksId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public double getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(double marksObtained) {
        this.marksObtained = marksObtained;
    }

    public double getMaximumMarks() {
        return maximumMarks;
    }

    public void setMaximumMarks(double maximumMarks) {
        this.maximumMarks = maximumMarks;
    }
}