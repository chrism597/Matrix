import components.matrix.Matrix;
import components.matrix.Matrix1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Use case for {@code Matrix}: a calculator where the user gets to choose the
 * matrices and the operation to perform on them.
 *
 * @author Christopher Ma
 */
public final class MatrixCalculator {

    /**
     * Private constructor so this class cannot be instantiated.
     */
    private MatrixCalculator() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        out.print("Choose the number of rows in A: ");
        int aRows = in.nextInteger();
        out.print("Choose the number of columns in A: ");
        int aColumns = in.nextInteger();
        Matrix a = new Matrix1L(aRows, aColumns);

        out.println("Enter the entries of matrix A:");
        out.println("Entries are entered row by row, each row must be filled "
                + "before going to the next row");
        for (int i = 0; i < aRows; i++) {
            for (int j = 0; j < aColumns; j++) {
                out.print("The entry for row " + (i + 1) + ", column " + (j + 1)
                        + ": ");
                a.setEntry(i, j, in.nextDouble());
            }
        }

        out.print("Choose the number of rows in B: ");
        int bRows = in.nextInteger();
        out.print("Choose the number of columns in B: ");
        int bColumns = in.nextInteger();
        Matrix b = new Matrix1L(bRows, bColumns);

        out.println("Enter the entries of matrix B:");
        out.println("Entries are entered row by row, each row must be filled "
                + "before going to the next row");
        for (int i = 0; i < bRows; i++) {
            for (int j = 0; j < bColumns; j++) {
                out.print("The entry for row " + (i + 1) + ", column " + (j + 1)
                        + ": ");
                b.setEntry(i, j, in.nextDouble());
            }
        }

        out.println("A = ");
        out.println(a.toString());
        out.println("B = ");
        out.println(b.toString());

        boolean sameSize = aRows == bRows && aColumns == bColumns;

        String chooseOperation = "";
        while (!chooseOperation.equals("0")) {
            out.println();
            out.println("1. A + B");
            out.println("2. A - B");
            out.println("3. B - A");
            out.println("4. A * B");
            out.println("5. B * A");
            out.println("6. Transpose of A");
            out.println("7. Transpose of B");
            out.println("8. Determinant of A");
            out.println("9. Determinant of B");
            out.println("0. Quit");
            out.print("Choose an option: ");
            chooseOperation = in.nextLine().trim();

            Matrix copyA = new Matrix1L(aRows, aColumns);
            copyA.matrixAddition(a);
            Matrix copyB = new Matrix1L(bRows, bColumns);
            copyB.matrixAddition(b);

            if (chooseOperation.equals("1")) {
                if (sameSize) {
                    copyA.matrixAddition(b);
                    out.println(copyA.toString());
                } else {
                    out.println("Error: A and B must be the same size.");
                }
            } else if (chooseOperation.equals("2")) {
                if (sameSize) {
                    copyA.matrixSubtraction(b);
                    out.println(copyA.toString());
                } else {
                    out.println("Error: A and B must be the same size.");
                }
            } else if (chooseOperation.equals("3")) {
                if (sameSize) {
                    copyB.matrixSubtraction(a);
                    out.println(copyB.toString());
                } else {
                    out.println("Error: A and B must be the same size.");
                }
            } else if (chooseOperation.equals("4")) {
                if (aColumns == bRows) {
                    copyA.matrixMultiplication(b);
                    out.println(copyA.toString());
                } else {
                    out.println("Error: A's columns must equal B's rows.");
                }
            } else if (chooseOperation.equals("5")) {
                if (bColumns == aRows) {
                    copyB.matrixMultiplication(a);
                    out.println(copyB.toString());
                } else {
                    out.println("Error: B's columns must equal A's rows.");
                }
            } else if (chooseOperation.equals("6")) {
                copyA.transpose();
                out.println(copyA.toString());
            } else if (chooseOperation.equals("7")) {
                copyB.transpose();
                out.println(copyB.toString());
            } else if (chooseOperation.equals("8")) {
                if (a.isSquare()) {
                    out.println("det(A) = " + a.determinant());
                } else {
                    out.println("Error: A must be square.");
                }
            } else if (chooseOperation.equals("9")) {
                if (b.isSquare()) {
                    out.println("det(B) = " + b.determinant());
                } else {
                    out.println("Error: B must be square.");
                }
            } else if (!chooseOperation.equals("0")) {
                out.println("Invalid option, try again.");
            }
        }

        in.close();
        out.close();
    }
}