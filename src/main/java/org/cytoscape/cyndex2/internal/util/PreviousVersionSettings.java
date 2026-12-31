package org.cytoscape.cyndex2.internal.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The settings folder of an app has its version in the name, so an update starts with an empty one.
 * This carries over the saved NDEx sign-ins.
 */
public class PreviousVersionSettings {

	private PreviousVersionSettings() {
	}

	/**
	 * Copies the sign-ins of the version that saved them last. Does nothing if this version already
	 * has its own list, even an empty one: the user may have removed them all.
	 */
	public static void copyTo(final File configDir, final String appName) {
		if (new File(configDir, FilePath.ADDED_SERVERS).exists())
			return;

		final File[] others = configDir.getAbsoluteFile().getParentFile()
				.listFiles(dir -> dir.getName().startsWith(appName + "-") && !dir.getName().equals(configDir.getName())
						&& new File(dir, FilePath.ADDED_SERVERS).isFile());
		if (others == null)
			return;

		final Optional<File> latest = Arrays.stream(others)
				.max(Comparator.comparingLong(dir -> new File(dir, FilePath.ADDED_SERVERS).lastModified()));
		if (!latest.isPresent())
			return;

		// The list goes last: its presence means that the copy is complete
		for (String name : new String[] { FilePath.SELECTED_SERVER, FilePath.ADDED_SERVERS }) {
			final File source = new File(latest.get(), name);
			final File target = new File(configDir, name);
			if (!source.isFile() || target.exists())
				continue;
			try {
				Files.copy(source.toPath(), target.toPath());
			} catch (IOException e) {
				Logger.getLogger(PreviousVersionSettings.class.getName()).log(Level.WARNING,
						"Could not copy the NDEx sign-ins from " + source, e);
				return;
			}
		}
	}
}
