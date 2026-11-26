package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ComplexMatrixTest {
    @Test
    void storesAndUpdatesRealAndImaginaryParts() {
        float[][] real = {{1, 2}};
        float[][] imaginary = {{3, 4}};
        ComplexMatrix matrix = new ComplexMatrix(real, imaginary);
        assertSame(real, matrix.getReal());
        assertSame(imaginary, matrix.getImag());

        float[][] replacement = {{5}};
        matrix.setReal(replacement);
        assertSame(replacement, matrix.getReal());
        assertArrayEquals(new int[]{2, 3}, new int[]{
                new ComplexMatrix(2, 3).getReal().length,
                new ComplexMatrix(2, 3).getImag()[0].length
        });
    }
}
