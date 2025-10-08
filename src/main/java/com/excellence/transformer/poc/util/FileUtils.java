package com.excellence.transformer.poc.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

	private FileUtils() {

	}

	/**
	 * Recursively collects all .java files from the given folder.
	 *
	 * @param folderPath path to the folder containing Java files
	 * @return list of .java file paths 
	 * @throws IOException if file traversal fails
	 */
	public static List<Path> getJavaFilesFromFolder(String folderPath) throws IOException {
		List<Path> javaFiles = new ArrayList<>();

		Files.walk(new File(folderPath).toPath()).filter(p -> p.toString().endsWith(".java")).forEach(javaFiles::add);

		return javaFiles;
	}
}
