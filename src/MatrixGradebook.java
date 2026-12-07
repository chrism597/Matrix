import components.matrix.Matrix;
import components.matrix.Matrix1L;

/**
 * Use case for {@code Matrix}: a gradebook that uses a {@code Matrix} as its
 * representation. Each row is a student and each column is an assignment.
 *
 * @author Christopher Ma
 */
public final class MatrixGradebook {

    /**
     * Number of students in the example.
     */
    private static final int STUDENTS = 3;

    /**
     * Number of assignments in the example.
     */
    private static final int ASSIGNMENTS = 3;

    /**
     * Example student names.
     */
    private static final String[] NAMES = { "Alice", "Bob", "Carol" };

    /**
     * Example weights for homework, midterm, and final.
     */
    private static final double[] WEIGHTS = { 0.3, 0.3, 0.4 };

    /**
     * Example scores, one row per student.
     */
    private static final double[][] SCORES = { { 90, 85, 88 }, { 75, 80, 70 },
            { 100, 95, 92 } };

    /**
     * Scores: the entry at row i, column j is student i's score on assignment
     * j.
     */
    private Matrix scores;

    /**
     * Weights: the entry at row j is how much assignment j counts toward the
     * final grade.
     */
    private Matrix weights;

    /**
     * Creates an empty gradebook.
     *
     * @param students
     *            the number of students
     * @param assignments
     *            the number of assignments
     * @requires students >= 0 and assignments >= 0
     * @ensures every score and weight is 0
     */
    public MatrixGradebook(int students, int assignments) {
        assert students >= 0 && assignments >= 0 : ""
                + "Violation of: students >= 0 and assignments >= 0";

        this.scores = new Matrix1L(students, assignments);
        this.weights = new Matrix1L(assignments, 1);
    }

    /**
     * Records a student's score on an assignment.
     *
     * @param student
     *            the student's index
     * @param assignment
     *            the assignment's index
     * @param score
     *            the score
     * @updates this
     * @requires 0 <= student < [number of students] and 0 <= assignment <
     *           [number of assignments]
     * @ensures [the score of student on assignment is score]
     */
    public void setScore(int student, int assignment, double score) {
        assert 0 <= student && student < this.scores.rows() : ""
                + "Violation of: student is valid";
        assert 0 <= assignment && assignment < this.scores.columns() : ""
                + "Violation of: assignment is valid";

        this.scores.setEntry(student, assignment, score);
    }

    /**
     * Sets how much an assignment counts toward the final grade.
     *
     * @param assignment
     *            the assignment's index
     * @param weight
     *            the weight, such as 0.3 for 30%
     * @updates this
     * @requires 0 <= assignment < [number of assignments]
     * @ensures [the weight of assignment is weight]
     */
    public void setWeight(int assignment, double weight) {
        assert 0 <= assignment && assignment < this.weights.rows() : ""
                + "Violation of: assignment is valid";

        this.weights.setEntry(assignment, 0, weight);
    }

    /**
     * Reports a student's weighted final grade.
     *
     * @param student
     *            the student's index
     * @return the student's final grade
     * @requires 0 <= student < [number of students]
     * @ensures finalGrade = [sum of student's scores times their weights]
     */
    public double finalGrade(int student) {
        assert 0 <= student && student < this.scores.rows() : ""
                + "Violation of: student is valid";

        Matrix grades = new Matrix1L(this.scores.rows(), this.scores.columns());
        grades.matrixAddition(this.scores);
        grades.matrixMultiplication(this.weights);
        return grades.entry(student, 0);
    }

    /**
     * Reports the class average on an assignment.
     *
     * @param assignment
     *            the assignment's index
     * @return the average score on that assignment
     * @requires 0 <= assignment < [number of assignments] and [number of
     *           students] > 0
     * @ensures assignmentAverage = [average of every student's score on
     *          assignment]
     */
    public double assignmentAverage(int assignment) {
        assert 0 <= assignment && assignment < this.scores.columns() : ""
                + "Violation of: assignment is valid";
        assert this.scores.rows() > 0 : "Violation of: there are students";

        double total = 0;
        for (int i = 0; i < this.scores.rows(); i++) {
            total += this.scores.entry(i, assignment);
        }
        return total / this.scores.rows();
    }

    @Override
    public String toString() {
        return this.scores.toString();
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        MatrixGradebook book = new MatrixGradebook(STUDENTS, ASSIGNMENTS);

        for (int j = 0; j < ASSIGNMENTS; j++) {
            book.setWeight(j, WEIGHTS[j]);
        }
        for (int i = 0; i < STUDENTS; i++) {
            for (int j = 0; j < ASSIGNMENTS; j++) {
                book.setScore(i, j, SCORES[i][j]);
            }
        }

        System.out.println("Scores (homework, midterm, final):");
        System.out.println(book);

        System.out.println("\nFinal grades:");
        for (int i = 0; i < STUDENTS; i++) {
            System.out.printf("%s: %.2f%n", NAMES[i], book.finalGrade(i));
        }

        System.out.println("\nClass averages:");
        System.out.printf("Homework: %.2f%n", book.assignmentAverage(0));
        System.out.printf("Midterm: %.2f%n", book.assignmentAverage(1));
        System.out.printf("Final: %.2f%n", book.assignmentAverage(2));
    }
}