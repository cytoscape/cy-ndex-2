package org.cytoscape.cyndex2.internal.rest.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status of the CyNDEx-2 application.")
public class AppStatusResponse<T> {

	@Schema(description = "Current application type opened by CyNDEx app", requiredMode = Schema.RequiredMode.REQUIRED, allowableValues = { "choose", "save" })
	public String widget;

	@Schema(description = "Parameters for NDEx save and load", requiredMode = Schema.RequiredMode.REQUIRED)
	public T parameters;

}
