package org.cytoscape.cyndex2.internal.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class PreviousVersionSettingsTest {

	private static final String APP = "org.cytoscape.cyndex2";

	@Rule
	public TemporaryFolder folder = new TemporaryFolder();

	private File current;

	@Before
	public void setUp() throws IOException {
		current = folder.newFolder(APP + "-3.8.2");
	}

	private File version(String name, String servers, long modified) throws IOException {
		final File dir = folder.newFolder(name);
		write(dir, FilePath.ADDED_SERVERS, servers);
		write(dir, FilePath.SELECTED_SERVER, "selected " + servers);
		new File(dir, FilePath.ADDED_SERVERS).setLastModified(modified);
		return dir;
	}

	private static void write(File dir, String name, String text) throws IOException {
		Files.write(new File(dir, name).toPath(), text.getBytes("UTF-8"));
	}

	private String read(String name) throws IOException {
		return new String(Files.readAllBytes(new File(current, name).toPath()), "UTF-8");
	}

	@Test
	public void theLastSavedSignInsAreCopied() throws IOException {
		version(APP + "-3.10.0", "older", 1_000_000);
		version(APP + "-3.7.5", "latest", 2_000_000);
		version("org.other.app-1.0", "other app", 3_000_000);
		folder.newFolder(APP + "-3.8.1"); // used without signing in
		PreviousVersionSettings.copyTo(current, APP);
		assertEquals("latest", read(FilePath.ADDED_SERVERS));
		assertEquals("selected latest", read(FilePath.SELECTED_SERVER));
	}

	@Test
	public void ownSignInsAreKept() throws IOException {
		version(APP + "-3.8.1", "previous", 2_000_000);
		write(current, FilePath.ADDED_SERVERS, "[]");
		PreviousVersionSettings.copyTo(current, APP);
		assertEquals("[]", read(FilePath.ADDED_SERVERS));
		assertFalse(new File(current, FilePath.SELECTED_SERVER).exists());
	}

	@Test
	public void aFirstInstallHasNothingToCopy() {
		PreviousVersionSettings.copyTo(current, APP);
		assertEquals(0, current.list().length);
	}
}
