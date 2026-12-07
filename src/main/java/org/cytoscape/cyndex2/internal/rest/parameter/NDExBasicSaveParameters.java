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
	@ApiModelProperty(value = "UUID of an existing NDEx network to overwrite. When omitted, an update uses the "
			+ "UUID this network was previously saved with. Ignored when creating.",
			example = "12345678-abcd-1234-abcd-1234567890ab", required = false)
	public String networkId;
	@ApiModelProperty(value = "Visibility to apply on NDEx: PUBLIC, PRIVATE or UNLISTED. "
			+ "When omitted the server's default is left in place. Single networks only; "
			+ "not supported when saving a collection.", example = "PRIVATE", required = false)
	public String visibility;
	@ApiModelProperty(value = "NDEx folder to place the network in, given as a folder name or UUID. "
			+ "Single networks only; not supported when saving a collection.",
			example = "My Project", required = false)
	public String folder;

	public NDExBasicSaveParameters() {
		super();
	}

}