package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {
    private Long id;
    private String name;
    private String surname;
    private int exam;
    private String mark;
    private String calculateMark(int examScore) {
        if (examScore >= 90) return "A";
        else if (examScore >= 75) return "B";
        else if (examScore >= 60) return "C";
        else if (examScore >= 50) return "D";
        else return "F";
    }
    public void setExam(int exam) {
        this.exam = exam;
        this.mark = calculateMark(exam);
    }
}
