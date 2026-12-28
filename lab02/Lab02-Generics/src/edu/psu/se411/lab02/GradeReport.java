package edu.psu.se411.lab02;

public class GradeReport {

    public static Pipeline<String, String> build() {
        return Pipeline.<String>start()
                .then(new ParseLine())
                .then(pair -> pair.withSecond(letterFor(pair.getSecond())))
                .then(pair -> pair.getFirst().toUpperCase() + ": " + pair.getSecond());
    }

    private static String letterFor(int grade) {
        if (grade >= 90) {
            return "A";
        }
        if (grade >= 80) {
            return "B";
        }
        if (grade >= 70) {
            return "C";
        }
        if (grade >= 60) {
            return "D";
        }
        return "F";
    }
}