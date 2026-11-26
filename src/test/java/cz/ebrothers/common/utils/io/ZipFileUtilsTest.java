package cz.ebrothers.common.utils.io;

import org.junit.jupiter.api.Test;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZipFileUtilsTest {
    @Test
    void recognizesZipHeaderWithoutConsumingTheStream() throws IOException {
        BufferedInputStream zip = new BufferedInputStream(new ByteArrayInputStream(
                new byte[]{0x50, 0x4b, 0x03, 0x04, 0x00}));
        assertTrue(ZipFileUtils.isZipFile(zip));
        assertEquals(0x50, zip.read());

        BufferedInputStream other = new BufferedInputStream(new ByteArrayInputStream(
                new byte[]{0x01, 0x02, 0x03, 0x04}));
        assertFalse(ZipFileUtils.isZipFile(other));
    }
}
