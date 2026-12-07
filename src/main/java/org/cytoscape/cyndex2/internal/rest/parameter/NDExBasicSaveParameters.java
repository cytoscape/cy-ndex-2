package org.cytoscape.cyndex2.internal.rest.parameter;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Required parameters for updading network(s) to NDEx.")
public class NDExBasicSaveParameters {

	@Schema(description = "NDEx username", requiredMode = Schema.RequiredMode.REQUIRED, example = "username")
	public String username;
	@Schema(description = "Password for the NDEx account", requiredMode = Schema.RequiredMode.REQUIRED, example = "password")
	public String password;
	@Schema(description = "URL of NDEx V2 API server", requiredMode = Schema.RequiredMode.REQUIRED, example = "http://ndexbio.org/v2")
	public String serverUrl;
	@Schema(description = "Network metadata", requiredMode = Schema.RequiredMode.REQUIRED)
	public Map<String, String> metadata;

	public NDExBasicSaveParameters() {
		super();
	}

}