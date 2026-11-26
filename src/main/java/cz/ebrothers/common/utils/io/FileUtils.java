package cz.ebrothers.common.utils.io;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * File utilities.
 *
 * @version 1.0.0 12.10.2018
 */
public final class FileUtils {

	private FileUtils() {
	}

	/**
	 * Extracts the file from the jar archive into a temporary file with the specified prefix and suffix.
	 *
	 * @param loader        the class loader used to locate the resource
	 * @param resource      the resource path within the jar
	 * @param tmpFilePrefix the prefix for the temporary file name
	 * @param tmpFileSuffix the suffix for the temporary file name
	 * @return the temporary file containing the extracted resource
	 * @throws IOException if the resource cannot be read or written
	 */
	public static File extractResourceToTempFile(Class<?> loader, String resource, String tmpFilePrefix, String tmpFileSuffix)
			throws IOException {

		File tempFile = File.createTempFile(tmpFilePrefix, tmpFileSuffix);
		tempFile.deleteOnExit();

		extractFileFromJar(loader, resource, tempFile);

		return tempFile;
	}

	/**
	 * Extracts the file from the jar archive.
	 *
	 * @param loader  the class loader used to locate the resource
	 * @param resource the resource path within the jar
	 * @param file    the destination file to create
	 * @throws IOException if the resource cannot be read or written
	 */
	public static void extractFileFromJar(Class<?> loader, String resource, File file) throws IOException {
		try (InputStream in = loader.getResourceAsStream(resource); OutputStream out = new BufferedOutputStream(new FileOutputStream(file))) {
			if (in == null) {
				throw new IOException("Invalid input resouce: " + resource);
			}
			copyInputStream(in, out);
		}
	}

	/**
	 * Copies the contents of the input stream into the output stream.
	 *
	 * @param in  the input stream
	 * @param out the output stream
	 * @throws IOException if an I/O error occurs
	 */
	private static void copyInputStream(InputStream in, OutputStream out) throws IOException {
		final int bufferLength = 1024;
		byte[] buffer = new byte[bufferLength];
		int len;

		while ((len = in.read(buffer)) >= 0) {
			out.write(buffer, 0, len);
		}
	}
}
