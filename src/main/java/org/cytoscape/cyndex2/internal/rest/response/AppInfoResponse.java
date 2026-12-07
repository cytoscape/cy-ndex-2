package org.cytoscape.cyndex2.internal.rest.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Basic information of CyNDEx-2 app and its REST API.")
public class AppInfoResponse {

	@Schema(description = "CyNDEx-2 app version")
	public String appVersion;

	@Schema(description = "CyNDEx-2 REST API version")
	public String apiVersion;

	@Schema(description = "Official name of this app")
	public String appName;

	@Schema(description = "Short description of this app")
	public String description;
}
