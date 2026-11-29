package components.matrix;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for {@code Matrix1L}'s constructors, Standard methods, and
 * kernel methods.
 *
 * @author Christopher Ma
 */
public class Matrix1LTest {

    /**
     * Number of rows in {@code WIDE}.
     */
    private static final int ROWS = 2;

    /**
     * Number of columns in {@code WIDE}.
     */
    private static final int COLUMNS = 3;

    /**
     * A 2 x 2 matrix.
     */
    private static final double[][] SQUARE = { { 1, 2 }, { 3, 4 } };

    /**
     * {@code SQUARE} with the entry at row 0, column 1 set to -1.
     */
    private static final double[][] SQUARE_CHANGED = { { 1, -1 }, { 3, 4 } };

    /**
     * A 2 x 3 matrix.
     */
    private static final double[][] WIDE = { { 1, 2, 3 }, { 4, 5, 6 } };

    /**
     * A 2 x 3 matrix of zeros.
     */
    private static final double[][] WIDE_ZEROS = { { 0, 0, 0 }, { 0, 0, 0 } };

    /**
     * Invokes the no-argument {@code Matrix1L} constructor.
     *
     * @return the new matrix
     * @ensures constructorTest = [a 0 x 0 matrix]
     */
    private Matrix constructorTest() {
        return new Matrix1L();
    }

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

    @Test
    public final void testNoArgumentConstructor() {
        Matrix m = this.constructorTest();

        assertEquals(0, m.rows());
        assertEquals(0, m.columns());
    }

    @Test
    public final void testConstructor() {
        Matrix m = new Matrix1L(ROWS, COLUMNS);
        Matrix mExpected = this.createFromArgsTest(WIDE_ZEROS);

        assertEquals(mExpected, m);
    }

    @Test
    public final void testNewInstance() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix mExpected = this.createFromArgsTest(SQUARE);

        Matrix fresh = m.newInstance();

        assertEquals(this.constructorTest(), fresh);
        assertEquals(mExpected, m);
    }

    @Test
    public final void testClear() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix mExpected = this.constructorTest();

        m.clear();

        assertEquals(mExpected, m);
    }

    @Test
    public final void testTransferFrom() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix source = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(WIDE);
        Matrix sourceExpected = this.constructorTest();

        m.transferFrom(source);

        assertEquals(mExpected, m);
        assertEquals(sourceExpected, source);
    }

    @Test
    public final void testSetDimensions() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix mExpected = this.createFromArgsTest(WIDE_ZEROS);

        m.setDimensions(ROWS, COLUMNS);

        assertEquals(mExpected, m);
    }

    @Test
    public final void testSetDimensionsToZero() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix mExpected = this.constructorTest();

        m.setDimensions(0, 0);

        assertEquals(mExpected, m);
    }

    @Test
    public final void testEntry() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(WIDE);

        double value = m.entry(1, 2);

        assertEquals(WIDE[1][2], value, 0);
        assertEquals(mExpected, m);
    }

    @Test
    public final void testSetEntry() {
        Matrix m = this.createFromArgsTest(SQUARE);
        Matrix mExpected = this.createFromArgsTest(SQUARE_CHANGED);

        m.setEntry(0, 1, -1);

        assertEquals(mExpected, m);
    }

    @Test
    public final void testRows() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(WIDE);

        int rows = m.rows();

        assertEquals(ROWS, rows);
        assertEquals(mExpected, m);
    }

    @Test
    public final void testColumns() {
        Matrix m = this.createFromArgsTest(WIDE);
        Matrix mExpected = this.createFromArgsTest(WIDE);

        int columns = m.columns();

        assertEquals(COLUMNS, columns);
        assertEquals(mExpected, m);
    }

    @Test
    public final void testColumnsZeroRows() {
        Matrix m = new Matrix1L(0, COLUMNS);

        int columns = m.columns();

        assertEquals(COLUMNS, columns);
        assertEquals(0, m.rows());
    }

}