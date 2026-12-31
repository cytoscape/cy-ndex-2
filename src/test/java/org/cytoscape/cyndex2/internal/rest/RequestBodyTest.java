package org.cytoscape.cyndex2.internal.rest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.cytoscape.cyndex2.internal.rest.parameter.NDExBasicSaveParameters;
import org.cytoscape.cyndex2.internal.rest.parameter.NDExImportParameters;
import org.cytoscape.cyndex2.internal.rest.parameter.NDExSaveParameters;
import org.junit.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * CyREST reads request bodies with a plain Jackson mapper. That needs a default constructor, and by default
 * it rejects fields the class does not have. Existing scripts send such fields, "isPublic" on an update for one.
 */
public class RequestBodyTest {

	private final ObjectMapper mapper = new ObjectMapper();

	@Test
	public void importParameters() throws Exception {
		NDExImportParameters params = mapper.readValue(
				"{\"uuid\":\"u\",\"serverUrl\":\"s\",\"username\":\"n\",\"password\":\"p\",\"accessKey\":\"k\","
						+ "\"idToken\":\"t\",\"createView\":true,\"userId\":\"old name\"}",
				NDExImportParameters.class);
		assertEquals("u", params.uuid);
		assertEquals("s", params.serverUrl);
		assertEquals("n", params.username);
		assertEquals("p", params.password);
		assertEquals("k", params.accessKey);
		assertEquals("t", params.idToken);
		assertTrue(params.createView);
	}

	@Test
	public void saveParameters() throws Exception {
		NDExSaveParameters params = mapper.readValue(
				"{\"username\":\"n\",\"isPublic\":false,\"metadata\":{\"name\":\"x\"},\"visibility\":\"PRIVATE\",\"other\":1}",
				NDExSaveParameters.class);
		assertEquals("n", params.username);
		assertFalse(params.isPublic);
		assertEquals("x", params.metadata.get("name"));
		assertEquals("PRIVATE", params.visibility);
	}

	@Test
	public void omittedIsPublicStaysUnset() throws Exception {
		assertNull(mapper.readValue("{}", NDExSaveParameters.class).isPublic);
	}

	@Test
	public void updateParametersIgnoreIsPublic() throws Exception {
		assertEquals("n", mapper.readValue("{\"username\":\"n\",\"isPublic\":true}",
				NDExBasicSaveParameters.class).username);
	}
}
