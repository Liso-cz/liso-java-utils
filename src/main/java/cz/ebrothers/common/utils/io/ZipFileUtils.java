package cz.ebrothers.common.utils.io;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/**
 * User: Liso_cz Date: 03.11.2020 Time: 0:22
 */
public final class ZipFileUtils {

    private ZipFileUtils() {

    }

    /**
     * Returns {@code true} if the given stream is zip compressed.
     *
     * @param stream the stream to check
     * @return {@code true} if the stream is zip compressed
     * @throws IOException if an I/O error occurs while reading the stream header
     */
    public static boolean isZipFile(BufferedInputStream stream) throws IOException {
        stream.mark(4);
        byte[] header = new byte[4];
        stream.read(header);
        stream.reset();

        ByteBuffer bf = ByteBuffer.wrap(header);
        int headerInt = bf.getInt();
        boolean result = headerInt == 0x504B0304 || headerInt == 0x504B0506 || headerInt == 0x504B0708;
        return result;
    }
}
