package cz.ebrothers.common.utils.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FileUtilsTest {
    @TempDir
    Path tempDir;

    @Test
    void extractsClasspathResourceToFileAndTemporaryFile() throws IOException {
        File destination = tempDir.resolve("class-file.bin").toFile();
        FileUtils.extractFileFromJar(FileUtilsTest.class, "FileUtilsTest.class", destination);
        assertTrue(destination.length() > 0);

        File temporary = FileUtils.extractResourceToTempFile(
                FileUtilsTest.class, "FileUtilsTest.class", "resource", ".bin");
        assertTrue(Files.size(temporary.toPath()) > 0);
    }

    @Test
    void reportsMissingResources() {
        File destination = tempDir.resolve("missing.bin").toFile();
        assertThrows(IOException.class,
                () -> FileUtils.extractFileFromJar(FileUtilsTest.class, "missing-resource", destination));
    }
}
