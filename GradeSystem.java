public class GradeSystem {

    // PART 1: High-level method
    public static void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }

        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }

    // Helper methods
    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {
        if (score >= 80) return 'A';
        else if (score >= 70) return 'B';
        else if (score >= 60) return 'C';
        else if (score >= 50) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Excellent performance!");
                break;
            case 'B':
                System.out.println("Very good job!");
                break;
            case 'C':
                System.out.println("Good effort!");
                break;
            case 'D':
                System.out.println("You passed, but improve.");
                break;
            default:
                System.out.println("Failed. Work harder next time.");
        }
    }

    // PART 2: Method overloading
    public static double calculateClassAverage(double s1, double s2) {
        return (s1 + s2) / 2;
    }

    public static double calculateClassAverage(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3;
    }

    public static double calculateClassAverage(double[] scores) {
        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    // PART 3: Chained refinement
    public static double getFinalGPA(double numericScore) {
        char letter = calculateLetterGrade(numericScore);
        return calculateGPA(letter);
    }

    public static double calculateGPA(char letter) {
        switch (letter) {
            case 'A': return 4.0;
            case 'B': return 3.0;
            case 'C': return 2.0;
            case 'D': return 1.0;
            default: return 0.0;
        }
    }

    // Main method (for testing)
    public static void main(String[] args) {
        executeGradeReport(85);

        double avg1 = calculateClassAverage(70, 80);
        double avg2 = calculateClassAverage(60, 70, 80);
        double avg3 = calculateClassAverage(new double[]{75, 85, 90});

        System.out.println("Average 1: " + avg1);
        System.out.println("Average 2: " + avg2);
        System.out.println("Average 3: " + avg3);

        System.out.println("Final GPA: " + getFinalGPA(78));
    }
}
