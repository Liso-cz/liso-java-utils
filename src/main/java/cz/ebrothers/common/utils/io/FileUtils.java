package cz.ebrothers.common.utils;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * File utilities.
 * @version 1.0.0 12.10.2018
 */
public final class FileUtils {

	/**
	 * Extract the file from the jar archive in a temporary file of the specified prefix and suffix. 
	 */
	public static File extractResourceToTempFile(Class<?> loader, String resource, String tmpFilePrefix, String tmpFileSuffix) 
			throws IOException {
		
		File tempFile = File.createTempFile(tmpFilePrefix, tmpFileSuffix);
		tempFile.deleteOnExit();

		extractFileFromJar(loader, resource, tempFile);

		return tempFile;
	}

	/**
	 * Extract the file from the jar archive.
	 * 
	 * @param loader the loader
	 * @param resource the resource
	 * @param file the destination file to create
	 * @throws IOException -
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
	 * Copy the stream.
	 * 
	 * @param in the input
	 * @param out the output
	 * @throws IOException -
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
