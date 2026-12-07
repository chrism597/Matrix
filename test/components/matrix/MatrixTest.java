
package components.matrix;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for {@code Matrix}'s secondary methods and common methods
 * ({@code toString}, {@code equals}, {@code hashCode}).
 *
 * @author Christopher Ma
 */
public class MatrixTest {

    /**
     * A 1 x 1 matrix.
     */
    private static final double[][] ONE_BY_ONE = { { 5 } };

    /**
     * Tolerance for comparing computed doubles.
     */
    private static final double DELTA = 1e-9;

    /**
     * A 2 x 2 matrix that is not symmetric.
     */
    private static final double[][] A = { { 1, 2 }, { 3, 4 } };

    /**
     * A second 2 x 2 matrix.
     */
    private static final double[][] B = { { 5, 6 }, { 7, 8 } };

    /**
     * A + B.
     */
    private static final double[][] A_PLUS_B = { { 6, 8 }, { 10, 12 } };

    /**
     * A - B.
     */
    private static final double[][] A_MINUS_B = { { -4, -4 }, { -4, -4 } };

    /**
     * 2 * A.
     */
    private static final double[][] TWO_A = { { 2, 4 }, { 6, 8 } };

    /**
     * The 2 x 2 identity matrix.
     */
    private static final double[][] IDENTITY = { { 1, 0 }, { 0, 1 } };

    /**
     * A 2 x 2 singular matrix (second row is twice the first).
     */
    private static final double[][] SINGULAR = { { 1, 2 }, { 2, 4 } };

    /**
     * A 2 x 3 matrix.
     */
    private static final double[][] WIDE = { { 1, 2, 3 }, { 4, 5, 6 } };

    /**
     * The transpose of {@code WIDE} (3 x 2).
     */
    private static final double[][] TALL = { { 1, 4 }, { 2, 5 }, { 3, 6 } };

    /**
     * WIDE * TALL, which is symmetric because TALL is the transpose of WIDE.
     */
    private static final double[][] WIDE_TIMES_TALL = { { 14, 32 },
            { 32, 77 } };

    /**
     * A 3 x 3 matrix for testing the recursive determinant.
     */
    private static final double[][] THREE_BY_THREE = { { 2, 0, 1 }, { 1, 3, 2 },
            { 1, 1, 2 } };

    /**
     * The determinant of {@code THREE_BY_THREE}.
     */
    private static final double THREE_BY_THREE_DET = 6;

    /**
     * The expected {@code toString} of {@code A}.
     */
    private static final String A_STRING = "[    1.00    2.00 ]\n"
            + "[3.00    4.00 ]";

    /**
     * Creates and returns a {@code Matrix1L} with the given entries.
     *
     * @param values
     *            the entries, one inner array per row
     * @return the new matrix
     * @requires every row of values has the same length
     * @ensures createFromArgsTest = [matrix with the given entries]
     */
    private Matrix createFromArgsTest(double[][] values) {
        int rows = values.length;
        int columns = 0;
        if (rows > 0) {
            columns = values[0].length;
        }
        Matrix m = new Matrix1L(rows, columns);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                m.setEntry(r, c, values[r][c]);
            }
        }
        return m;
    }

    /**
     * Test matrixAddition with two 2 x 2 matrices, checking the sum and if the
     * parameter remain the same.
     */
    @Test
    public final void testMatrixAddition() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(B);
        Matrix mExpected = this.createFromArgsTest(A_PLUS_B);
        Matrix nExpected = this.createFromArgsTest(B);

        m.matrixAddition(n);

        assertEquals(mExpected, m);
        assertEquals(nExpected, n);
    }

    /**
     * Tests that adding a 0 x 0 matrix doesn't do anything.
     */
    @Test
    public final void testMatrixAdditionZeroMatrix() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = new Matrix1L(2, 2);
        Matrix mExpected = this.createFromArgsTest(A);

        m.matrixAddition(n);

        assertEquals(mExpected, m);
    }

    /**
     * Test matrixSubtraction on two 2 x 2 matrices, checking the
     * difference(including negatives) and that the paramter is the same.
     */
    @Test
    public final void testMatrixSubtraction() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(B);
        Matrix mExpected = this.createFromArgsTest(A_MINUS_B);
        Matrix nExpected = this.createFromArgsTest(B);

        m.matrixSubtraction(n);

        assertEquals(mExpected, m);
        assertEquals(nExpected, n);
    }

    /**
     * Tests that subtracting two equal matrices gives 0.
     */
    @Test
    public final void testMatrixSubtractionEqualMatrices() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(A);
        Matrix mExpected = new Matrix1L(2, 2);
        Matrix nExpected = this.createFromArgsTest(A);

        m.matrixSubtraction(n);

        assertEquals(mExpected, m);
        assertEquals(nExpected, n);
    }

    /**
     * Test meatricMultiplication with non-square matrices.
     */
    @Test
    public final void testMatrixMultiplication() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix n = this.createFromArgsTest(TALL);
        Matrix mExpected = this.createFromArgsTest(WIDE_TIMES_TALL);
        Matrix nExpected = this.createFromArgsTest(TALL);

        m.matrixMultiplication(n);

        assertEquals(mExpected, m);
        assertEquals(nExpected, n);
    }

    /**
     * Tests that multiplying by the identity matrix leaves the mtarix
     * unchanged.
     */
    @Test
    public final void testMatrixMultiplicationByIdentity() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(IDENTITY);
        Matrix mExpected = this.createFromArgsTest(A);

        m.matrixMultiplication(n);

        assertEquals(mExpected, m);
    }

    /**
     * Tests the determinant on a 3 x 3 matrix and that the matrix is unchanged.
     */
    @Test
    public final void testDeterminant() {
        Matrix m = this.createFromArgsTest(THREE_BY_THREE);
        Matrix mExpected = this.createFromArgsTest(THREE_BY_THREE);

        double det = m.determinant();

        assertEquals(THREE_BY_THREE_DET, det, DELTA);
        assertEquals(mExpected, m);
    }

    /**
     * Tests the dge case of a 0 x 0 matrix, checking if it returns
     * 1(determinant of a 0 x 0 matrix).
     */
    @Test
    public final void testDeterminantZeroByZero() {
        Matrix m = new Matrix1L();
        Matrix mExpected = new Matrix1L();

        double det = m.determinant();

        assertEquals(1, det, DELTA);
        assertEquals(mExpected, m);
    }

    /**
     * Tests that the determinant of a 1 x 1 matrix is the entry.
     */
    @Test
    public final void testDeterminantOneByOne() {
        Matrix m = this.createFromArgsTest(ONE_BY_ONE);

        double det = m.determinant();

        assertEquals(ONE_BY_ONE[0][0], det, DELTA);
    }

    /**
     * Tests that a singular matrix has a determinant of 0.
     */
    @Test
    public final void testDeterminantSingular() {
        Matrix m = this.createFromArgsTest(SINGULAR);

        double det = m.determinant();

        assertEquals(0, det, DELTA);
    }

    /**
     * Tests that isSquare returns true for a square matrixand leaves it
     * unchanged.
     */
    @Test
    public final void testIsSquare() {
        Matrix m = this.createFromArgsTest(A);
        Matrix mExpected = this.createFromArgsTest(A);

        boolean result = m.isSquare();

        assertEquals(true, result);
        assertEquals(mExpected, m);
    }

    /**
     * Tests that isSquare returns false for a non-square matrix.
     */
    @Test
    public final void testIsSquareFalse() {
        Matrix m = this.createFromArgsTest(WIDE);

        boolean result = m.isSquare();

        assertEquals(false, result);
    }

    /**
     * Tests transpose on a non-swuare matrix, checking if the rows and columns
     * flipped.
     */
    @Test
    public final void testTranspose() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(TALL);

        m.transpose();

        assertEquals(mExpected, m);
    }

    /**
     * Tests that transposing twice returns the original.
     */
    @Test
    public final void testTransposeTwice() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(WIDE);

        m.transpose();
        m.transpose();

        assertEquals(mExpected, m);
    }

    /**
     * Test scalarMultiplication using a positive.
     */
    @Test
    public final void testScalarMultiplication() {
        Matrix m = this.createFromArgsTest(A);
        Matrix mExpected = this.createFromArgsTest(TWO_A);

        m.scalarMultiplication(2);

        assertEquals(mExpected, m);
    }

    /**
     * Tests that multiplying by 0 turns every entry to 0.
     */
    @Test
    public final void testScalarMultiplicationByZero() {
        Matrix m = this.createFromArgsTest(A);
        Matrix mExpected = new Matrix1L(2, 2);

        m.scalarMultiplication(0);

        assertEquals(mExpected, m);
    }

    /**
     * Tests that isSymmetric returns true for a symmetric matrix.
     */
    @Test
    public final void testIsSymmetric() {
        Matrix m = this.createFromArgsTest(WIDE_TIMES_TALL);
        Matrix mExpected = this.createFromArgsTest(WIDE_TIMES_TALL);

        boolean result = m.isSymmetric();

        assertEquals(true, result);
        assertEquals(mExpected, m);
    }

    /**
     * Tests that isSymmetric returns false for a non-sqquare matrix.
     */
    @Test
    public final void testIsSymmetricNonSquare() {
        Matrix m = this.createFromArgsTest(WIDE);

        boolean result = m.isSymmetric();

        assertEquals(false, result);
    }

    /**
     * Tests that isSymmetrix returns false for a square matrix that's not
     * symmetric.
     */
    @Test
    public final void testIsSymmetricFalse() {
        Matrix m = this.createFromArgsTest(A);

        boolean result = m.isSymmetric();

        assertEquals(false, result);
    }

    /**
     * Tests that toString prints each row on its own line with aligned columns.
     */
    @Test
    public final void testToString() {
        Matrix m = this.createFromArgsTest(A);

        String result = m.toString();

        assertEquals(A_STRING, result);
    }

    /**
     * Tests the edge case of toString on a 0 x 0 matrix.
     */
    @Test
    public final void testToStringEmpty() {
        Matrix m = new Matrix1L();

        String result = m.toString();

        assertEquals("", result);
    }

    /**
     * Tests that equals returns true for equal two matrices.
     */
    @Test
    public final void testEquals() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(A);

        boolean result = m.equals(n);

        assertEquals(true, result);
    }

    /**
     * Tests that equals returns false for smae-szie matrices with different
     * entries.
     */
    @Test
    public final void testEqualsDifferentEntries() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(B);

        boolean result = m.equals(n);

        assertEquals(false, result);
    }

    /**
     * Test that equals returns false for matrices with different dimensions.
     */
    @Test
    public final void testEqualsDifferentDimensions() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix n = this.createFromArgsTest(TALL);

        boolean result = m.equals(n);

        assertEquals(false, result);
    }

    /**
     * Tests that equal matrices have the same hash code.
     */
    @Test
    public final void testHashCode() {
        Matrix m = this.createFromArgsTest(A);
        Matrix n = this.createFromArgsTest(A);

        int mHash = m.hashCode();
        int nHash = n.hashCode();

        assertEquals(mHash, nHash);
    }

}