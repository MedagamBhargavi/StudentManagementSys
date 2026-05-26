package util;

public class Validation {

    public static boolean isValidMarks(int marks) {

        return marks >= 0 && marks <= 100;
    }
}