package org.cytoscape.cyndex2.internal.rest.parameter;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Required parameters for saving network(s) to NDEx.")
public class NDExSaveParameters extends NDExBasicSaveParameters {
	@Schema(description = "Visibility of network", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
	public Boolean isPublic;

	/** For CyREST, which creates this object from the request body. */
	public NDExSaveParameters() {
	}

	public NDExSaveParameters(String username, String password, String serverUrl, Map<String, String> metadata, boolean writeCollection) {
		
		this.serverUrl = serverUrl;
		this.password = password;
		this.username = username;
		this.metadata = metadata;
		this.isPublic = false;
	}
}
