package org.cytoscape.cyndex2.internal.rest;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Summary of a network.")
public class SimpleNetworkSummary {

	@Schema(description = "SUID of the current network")
	public Long suid;

	@Schema(description = "NDEx UUID of the current network")
	public String uuid;

	@Schema(description = "Name of the current network")
	public String name;

	@Schema(description = "Network properties (attributes) in current network's table")
	public Map<String, Object> props;

}
