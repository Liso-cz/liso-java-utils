package cz.ebrothers.common.utils;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/**
 * User: Jan Fryblík Date: 03.11.2020 Time: 0:22
 */
public final class ZipFileUtils {

    private ZipFileUtils() {

    }

    /**
     * Returns {@code true} is stream is zip compressed.
     *
     * @return
     * @throws IOException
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
