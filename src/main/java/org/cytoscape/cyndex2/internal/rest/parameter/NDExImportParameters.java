package org.cytoscape.cyndex2.internal.rest.parameter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Required parameters for loading network(s) from NDEx.")
@JsonIgnoreProperties(ignoreUnknown = true)
public class NDExImportParameters {

	@Schema(description = "URL of NDEx V2 API server, defaults to http://ndexbio.org/v2", requiredMode = Schema.RequiredMode.REQUIRED, example = "http://ndexbio.org/v2")
	public String serverUrl;

	@Schema(description = "UUID of the NDEx network", requiredMode = Schema.RequiredMode.REQUIRED, example = "")
	public String uuid;
	
	@Schema(description = "NDEx username", example = "username")
	public String username;
	
	@Schema(description = "Password for the NDEx account", example = "password")
	public String password;

	@Schema(description = "NDEx access key", example = "")
	  public String accessKey;
	
	@Schema(description = "NDEx user's OAuth ID token", example = "")
	public String idToken;
	
	@Schema(description = "Explicitly create or don't create a view. Leave undefined to fall back on default behaviour.", example = "")
	public Boolean createView;
	
	/** For CyREST, which creates this object from the request body. */
	public NDExImportParameters() {
	}

	public NDExImportParameters(String uuid, String username, String password, String serverUrl, String accessKey, String IDToken, Boolean createView) {
		this.uuid = uuid;
		this.serverUrl = serverUrl;
		this.password = password;
		this.username = username;
	    this.accessKey = accessKey;
	    this.idToken = IDToken;
	    this.createView = createView;
	}
}
